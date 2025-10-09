# ⛽ Calculadora Combustível Mobile

Um aplicativo Android simples desenvolvido em Java + XML no Android Studio, com foco em calcular qual combustível é mais vantajoso: álcool ou gasolina.  
Projeto criado como parte dos estudos de desenvolvimento mobile nativo e lógica condicional.

---

## 🧠 Sobre o Projeto

O app Calculadora Combustível Mobile tem como objetivo:

- Praticar lógica condicional com base em valores numéricos
- Criar uma interface simples e funcional com campos de entrada
- Exibir resultados de forma clara e objetiva
- Trabalhar com validação de dados e interação com o usuário

---

## 🛠️ Tecnologias Utilizadas

| Categoria             | Ferramenta               |
|----------------------|--------------------------|
| IDE                  | Android Studio           |
| Linguagem            | Java                     |
| Layouts              | XML                      |
| Versão mínima Android| API 26 (Android 8.0 Oreo)|
| Estrutura de UI      | ConstraintLayout / LinearLayout |
| Componentes           | EditText, Button, TextView |

---

## 📱 Estrutura do Projeto

```
app/
 ├── java/
 │    └── br/ulbra/calculadoracombustivel/
 │         └── MainActivity.java
 ├── res/
 │    ├── layout/
 │    │     └── activity_main.xml
 │    └── values/
 │          └── strings.xml
 └── AndroidManifest.xml
```

---

## 🧩 Lógica de Funcionamento

A classe `MainActivity` realiza o seguinte fluxo:

1. O usuário insere os preços do álcool e da gasolina.
2. Ao clicar no botão, o app calcula a razão entre os valores.
3. Se o valor do álcool for menor que 70% do valor da gasolina, o app recomenda álcool. Caso contrário, recomenda gasolina.

```java
double resultado = precoAlcool / precoGasolina;
if (resultado >= 0.7) {
    txtResultado.setText("Melhor usar Gasolina");
} else {
    txtResultado.setText("Melhor usar Álcool");
}
```

---

## 🧰 Estrutura XML

O layout principal (`activity_main.xml`) contém:

- 2 EditText para entrada de preços
- 1 Button para calcular
- 1 TextView para exibir o resultado

Exemplo de uso do atributo `onClick`:

```xml
<Button
    android:id="@+id/btnCalcular"
    android:onClick="calcularMelhorCombustivel"
    android:text="Calcular"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"/>
```

---

## ✅ Funcionalidades Implementadas

- Entrada de preços de gasolina
- Cálculo da relação entre os valores
- Exibição da recomendação ideal
- Validação básica de campos vazios

---

## 🎯 Desafios Extras (para estudo)

🔹 Desafio 1 – Validação avançada  
Evite que o usuário insira letras ou símbolos inválidos.

🔹 Desafio 2 – Histórico de comparações  
Armazene os últimos cálculos realizados.

🔹 Desafio 3 – Interface aprimorada  
Adicione ícones, cores e fontes personalizadas para melhorar a usabilidade.

---

## 👨‍💻 Autor / Equipe

**Nome:** Ian Franco  
**Instituição:** São Lucas – Curso Técnico em Informática  
**Disciplina:** Desenvolvimento Mobile Android  
**Professor:** Jeferson Leon

---

## 📚 Licença

Este projeto foi desenvolvido para fins educacionais.  
Você pode modificar, reutilizar e distribuir livremente o código, mantendo os devidos créditos.

---

## 🚀 Let's Code!

> "A melhor forma de aprender é construindo. Então... bora codar!"
