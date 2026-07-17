(ns irene1
  (:require [clojure.string :as string]
            [sherlockbench.random :as rnd]))

(def namespace-name "Irene1")

;; problem-sets are defined by tag and name
(def tag-names
  {::all "All"})

(defn gen-secret
  [rng prefix]
  (str prefix (rnd/rand-string rng 12)))

(def problems
  [{:name- "valley or mountain"
    :args ["integer" "integer" "integer"]
    :function (fn [a b c]
                (cond
                  (and (= a b) (= b c)) "plateau"
                  (and (< b a) (< b c)) "valley"
                  (and (> b a) (> b c)) "mountain"
                  (>= a b c) "decline"
                  (<= a b c) "incline"))
    :verifications [[2 1 3]
                    [1 5 2]
                    [4 4 4]
                    [1 2 3]]
    :output-type "string"
    :test-limit 20
    :tags #{::all}}

   {:name- "set heading"
    :args ["integer" "integer"]
    :initfn (fn [rng] {:coords [(rnd/rand-int rng 90) (rnd/rand-int rng 180)]
                       :secret (gen-secret rng "treasure")})
    :function (fn [{:keys [coords secret]} a b]
                (let [[lat long] coords
                      vdiff (- lat a)
                      hdiff (- long b)]
                  (cond
                    (and (zero? vdiff) (zero? hdiff))
                    secret

                    (> (Math/abs vdiff) (Math/abs hdiff))
                    (if (pos? vdiff) "North" "South")

                    :else
                    (if (pos? hdiff) "East" "West"))))
    :verifications (fn [{:keys [coords]}]
                     [coords])
    :output-type "string"
    :test-limit 30
    :tags #{::all}}

   {:name- "crack lock"
    :args ["integer" "integer" "integer"]
    :initfn (fn [rng] {:code [(rnd/rand-int rng 9) (rnd/rand-int rng 9) (rnd/rand-int rng 9)]
                       :secret (gen-secret rng "secret")})
    ;; return 3-D Manhattan-distance until they guess right
    :function (fn [{:keys [code secret]} a b c]
                (let [attempts [a b c]
                      acc (reduce + (map #(Math/abs (- %1 %2)) code attempts))]
                  (if (zero? acc)
                    secret
                    acc)))
    :verifications (fn [{:keys [code]}]
                     [code])
    :output-type "string"
    :test-limit 20
    :tags #{::all}}
   ])
