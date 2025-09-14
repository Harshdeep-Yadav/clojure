(ns crud.handlers
  (:require [cheshire.core :as json]))

;; Home Route Handler
(defn home []
  "Hello World from Clojure 🚀")

;; GET "/users/:id"`
(defn get-user [id]
  {:status 200
   :headers {"Content-Type" "application/json"}
   :body (json/generate-string
          {:id id
           :name (str "User-" id "Harshdeep")
           :email "harshdeep@gmail.com"})})

;; GET "/users?name=...&age=..."
(defn search [req]
  (let [params (:query-params req)
        name   (get params "name")
        age    (get params "age")]
    {:status 200
     :headers {"Content-Type" "application/json"}
     :body (json/generate-string
            {:search "User Search"
             :name name
             :age age
             :result [{:id 1 :name "Alice"}
                      {:id 2 :name "Anup"}]})}))

;; POST "/users"
(defn create-user [req]
  (let [body (:body req)
        data (json/parse-string (slurp body) true)] ;; true => keyword keys
    {:status 201
     :headers {"Content-Type" "application/json"}
     :body (json/generate-string
            {:message "User created successfully"
             :user data})}))

;; DELETE "/users/:id?hard=true"
(defn delete-user [req]
  (let [id          (get-in req [:params :id])
        hard-delete (get-in req [:query-params "hard"])]
    {:status 200
     :headers {"Content-Type" "application/json"}
     :body (json/generate-string
            {:message (str "Deleted user " id)
             :hard-delete (boolean hard-delete)})}))
