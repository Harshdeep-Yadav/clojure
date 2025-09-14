(ns crud.middleware)

(defn wrap-logging [handler]
  (fn [req]
    (let [method (:request-method req)
          uri    (:uri req)]
      (println (str "[" (java.time.LocalDateTime/now) "] " method " " uri))
      (handler req))))
