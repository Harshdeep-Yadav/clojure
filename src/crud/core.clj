(ns crud.core
  (:require [ring.adapter.jetty :as jetty]
            [crud.routes :refer [app]]))

(defn -main []
  (println "🚀 Starting server on port 3000...")
  (jetty/run-jetty app {:port 3000 :join? false}))


