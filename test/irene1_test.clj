(ns irene1-test
  (:require [clojure.test :refer [deftest is run-tests]]
            [irene1 :refer [problems]]))

;; we need some helper functions to extract the function and call it
(defn find-map-by-key-value [key value coll]
  (some #(when (= (key %) value) %) coll))

(defn eval-fn [fn-name & args]
  (apply (:function (find-map-by-key-value :name- fn-name problems)) args))

(deftest placeholder
  (is (= 7 (eval-fn "foobar" 1 2 3)))
  )

(comment
  (run-tests)
  )
