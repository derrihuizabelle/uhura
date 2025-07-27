(ns uhura.ports.http-server
  (:require [ring.util.response :refer [response status]]
            [compojure.core :refer [defroutes GET POST]]
            [compojure.route :as route]
            [uhura.controllers.translation :as translation]
            [uhura.adapters.http-in :as http-in])
  (:import [java.time Instant]))

(defroutes app-routes
  (GET "/health" []
    (response {:status "ok" :timestamp (str (Instant/now))}))

  (POST "/translate" {body :body}
    (try
      (-> (http-in/in->text-to-translate body)
          (translation/translate)
          (response)
          (status 201))
      (catch Exception e
        (-> (response {:error "Could not translate" :details (.getMessage e)})
            (status 500)))))

  (route/not-found {:error "Oops not found"}))
