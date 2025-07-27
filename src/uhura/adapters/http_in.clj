(ns uhura.adapters.http-in)

(defn in->text-to-translate
  [body]
  (let [text (get-in body [:text])]
    (if (string? text)
      text
      (throw (ex-info "Invalid request body: text must be string" {:status 400})))))