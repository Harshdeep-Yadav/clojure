(ns crud.routes
  (:require [compojure.core :refer :all]
            [compojure.route :as route]
            [crud.handlers :as handlers]
            [crud.middleware :refer [wrap-logging]]))

;; Routes Definition
(defroutes base-routes
  ;; HOME Route
  (GET "/" [] handlers/home)

  ;; Path params example
  (GET "/users/:id" [id] (handlers/get-user id))

  ;; Query params example
  (GET "/search" [q] (handlers/search q))

  ;; POST example
  (POST "/users" req (handlers/create-user req))

  ; DELETE with path param + query param
  (DELETE "/users/:id" req (handlers/delete-user req))

  ;; 404 fallback
  (route/not-found "Page not found"))

;; Application with Middleware
(def app
  (-> base-routes
      wrap-logging))