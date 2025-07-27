(ns uhura.controllers.translation)

(defn add-prompt
  [text]
  (str "You are an experienced software engineer with excellent communication skills. 
       Rewrite the text below in a simple and clear way so that a non-technical person 
       (such as a product manager, designer, or client) can understand it. 
       Avoid technical jargon. Use examples or simple analogies if necessary.
       Original text: " text))

(defn translate [text]
  (-> (add-prompt text)))

;; make the chatgpt call
      
  
