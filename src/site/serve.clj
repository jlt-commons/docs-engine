(ns site.serve
  "The local preview server: the one function that actually binds a port.
   site.core builds the Ring handler; this namespace binds it with
   ring-chez.adapter on Jolt, or org.httpkit.server on Babashka. No task
   other than `serve` requires this namespace."
  (:require [site.core :as core]))

(defn- run-server! [handler port]
  (if (System/getProperty "babashka.version")
    ((requiring-resolve 'org.httpkit.server/run-server)
     handler {:ip "127.0.0.1" :port port})
    ((requiring-resolve 'ring-chez.adapter/run-server)
     handler {:port port :host "127.0.0.1"})))

(defn serve!
  "Builds, then serves output-dir at http://localhost:<port><base-path>
   until interrupted."
  [project port-str]
  (core/generate! project)
  (let [port       (Integer/parseInt (or port-str "3000"))
        output-dir (:output-dir project)
        base       (core/base-path (:base-path project))]
    (run-server! (core/make-static-handler output-dir base) port)
    (println (str "Serving " output-dir " at http://localhost:" port base "/"))
    @(promise)))
