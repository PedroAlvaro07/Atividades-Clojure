(ns integrador.core
  (:require [clojure.string :as str])
  (:gen-class))

(defn ler [mensagem]
  (print mensagem)
  (flush)
  (read-line))

(defn cadastrar-alunos []
  (loop [alunos []]
    (let [nome (ler "Digite o nome do aluno (ou ENTER para sair): ")]
      (if (empty? nome)
        alunos
        (let [nota (Double/parseDouble (ler "Digite a nota: "))]
          (recur (conj alunos {:nome nome :nota nota})))))))

(defn calcular-status [aluno]
  (assoc aluno :status (if (>= (:nota aluno) 6.0) "Aprovado" "Reprovado")))

(defn relatorio-notas [alunos]
  (if (empty? alunos)
    (println "Nenhum aluno cadastrado!")
    (do
      (println "\n=== RELATÓRIO DE NOTAS ===")
      (let [alunos-status (map calcular-status alunos)
            media (/ (reduce + (map :nota alunos)) (count alunos))]
        (doseq [a alunos-status]
          (println (:nome a) "- Nota:" (:nota a) "- Status:" (:status a)))
        (println "\nMédia geral da turma:" (format "%.2f" media))))))

(defn estatisticas [alunos]
  (if (empty? alunos)
    (println "Nenhum aluno cadastrado!")
    (let [alunos-status (map calcular-status alunos)
          total (count alunos)
          aprovados (count (filter #(= (:status %) "Aprovado") alunos-status))
          reprovados (- total aprovados)
          notas (map :nota alunos)
          maior (apply max notas)
          menor (apply min notas)
          media (/ (reduce + notas) total)]
      (println "\n=== ESTATÍSTICAS GERAIS ===")
      (println "Total de alunos:" total)
      (println "Aprovados:" aprovados)
      (println "Reprovados:" reprovados)
      (println "Maior nota:" maior)
      (println "Menor nota:" menor)
      (println "Média geral:" (format "%.2f" media)))))

(defn buscar-aluno [alunos]
  (if (empty? alunos)
    (println "Nenhum aluno cadastrado!")
    (let [nome (ler "Digite o nome do aluno a buscar: ")
          aluno (first (filter #(= (str/lower-case (:nome %))
                                   (str/lower-case nome))
                               (map calcular-status alunos)))]
      (if aluno
        (println "Aluno:" (:nome aluno) "- Nota:" (:nota aluno) "- Status:" (:status aluno))
        (println "Aluno não encontrado!")))))

(defn -main []
  (loop [alunos []]
    (println "\n=== MENU PRINCIPAL ===")
    (println "1 - Cadastrar Alunos")
    (println "2 - Relatório de Notas")
    (println "3 - Estatísticas Gerais")
    (println "4 - Buscar Aluno pelo Nome")
    (println "0 - Sair")
    (let [opcao (ler "Escolha uma opção: ")]
      (cond
        (= opcao "1") (recur (cadastrar-alunos))
        (= opcao "2") (do (relatorio-notas alunos) (recur alunos))
        (= opcao "3") (do (estatisticas alunos) (recur alunos))
        (= opcao "4") (do (buscar-aluno alunos) (recur alunos))
        (= opcao "0") (println "Encerrando o sistema...")
        :else (do (println "Opção inválida!") (recur alunos))))))
