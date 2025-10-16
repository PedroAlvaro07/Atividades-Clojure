(ns atividades.integrador)

(defn conceito [nota]
  (cond
    (>= nota 90) "A"
    (>= nota 80) "B"
    (>= nota 70) "C"
    (>= nota 60) "D"
    :else "F"))

(defn desempenho-geral [media]
  (cond
    (>= media 80) "Desempenho Geral: Turma Excelente!"
    (>= media 60) "Desempenho Geral: Bom Desempenho!"
    :else "Desempenho Geral: É necessário melhorar!"))

(defn -main []
  (println "Quantos alunos há na turma?")
  (let [qtd (Integer/parseInt (read-line))]
    (loop [i 1
           soma 0
           aprovados 0]
      (if (<= i qtd)
        (do

          (println "\nNome do aluno:")
          (let [nome (read-line)]
            (println (str "Nota de " nome ":"))

            (let [nota (Double/parseDouble (read-line))
                  conc (conceito nota)
                  novo-soma (+ soma nota)
                  novo-aprov (+ aprovados (if (>= nota 60) 1 0))]
                  
              (println (str "Conceito de " nome ": " conc))
              (recur (inc i) novo-soma novo-aprov))))

        (let [media (/ soma qtd)]
          (println "\n--- RESULTADOS FINAIS ---")
          (println (str "Média da turma: " media))
          (println (str "Número de aprovados: " aprovados))
          (println (desempenho-geral media)))))))
