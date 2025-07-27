(ns uhura.core
  (:require [ring.adapter.jetty :as jetty]
            [ring.middleware.json :refer [wrap-json-response wrap-json-body]]
            [uhura.ports.http-server :as http-server])
  (:gen-class))

;; middleware configs
(def app
  (-> http-server/app-routes
      (wrap-json-body {:keywords? true :bigdecimals? true})
      wrap-json-response))

;; server start
(defn start-server [port]
  (println (str "server started at " port))
  (jetty/run-jetty app {:port port :join? false}))

;; main function
(defn -main
  "entry point for the application,
  starts the server on the specified port."
  [& args]
  (let [port (if (first args)
               (Integer/parseInt (first args))
               3000)]
    (start-server port))) 
