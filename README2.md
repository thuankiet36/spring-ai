# 🚀 Development Roadmap: From RSS Sentiment to LLM Sentiment (Spring Boot + Spring AI)

This document describes the **versioned evolution** of a crypto risk analysis system, moving step by step from a basic RSS-based approach to a more advanced **LLM-powered, agentic AI architecture**.

The goal is to show **how the system grows**, not to rewrite everything at once.

---

## 🧩 Version 1 – RSS + Rule-based Sentiment (Baseline)

### 🎯 Goals of V1

* Build the **initial agent pipeline**
* Collect crypto news from **RSS feeds (Cointelegraph)**
* Provide a **baseline risk score** for the crypto market

---

### 🧠 How Version 1 Works

In Version 1, sentiment is determined using **simple keyword-based rules** applied to RSS news titles:

```text
if title contains "hack | ban | crash" → NEGATIVE
```

The overall flow:

```text
RSS → RssAgent → NewsSentimentAgent → Sentiment enum → CryptoRiskAgent
```

---

### 📁 Main Components in V1

| Component            | Responsibility                                   |
| -------------------- | ------------------------------------------------ |
| `RssAgent`           | Fetches RSS news from Cointelegraph              |
| `NewsSentimentAgent` | Keyword-based sentiment classification           |
| `Sentiment` enum     | Maps sentiment to a risk score                   |
| `CryptoRiskAgent`    | Aggregates results and produces final risk score |
| Controller           | Exposes `/api/crypto/risk` endpoint              |

---

### ⚠️ Limitations of V1

* No understanding of context (e.g. *"hackathon" ≠ "hack"*)
* No notion of sentiment intensity
* Does not reflect real market psychology

👉 Version 1 **works**, but it is **not truly AI**.

---

## 🚀 Version 2 – RSS + LLM Sentiment (Agentic AI Upgrade)

### 🎯 Goals of V2

* **Preserve the V1 architecture**
* Replace rule-based sentiment with **LLM-based semantic understanding**
* Move toward a **production-ready Agentic AI design**

---

### 🧠 How Version 2 Works

In Version 2:

* RSS remains the data source
* The LLM performs **only one task**: sentiment classification
* Agents and enums still own the **decision logic**

```text
RSS → Agent → LLM (Sentiment) → Enum (Rules) → Risk Score
```

---

### 📁 Changes Introduced in V2

#### 🆕 New Files

| File                 | Responsibility                            |
| -------------------- | ----------------------------------------- |
| `LlmSentimentTool`   | Calls the LLM and analyzes news sentiment |
| `SentimentResultDto` | Structured sentiment output from the LLM  |
| `JacksonConfig`      | Centralized `ObjectMapper` configuration  |

---

#### ✏️ Modified Files

| File                 | Change                                 |
| -------------------- | -------------------------------------- |
| `NewsSentimentAgent` | Keyword-based logic → LLM-based voting |

---

#### ❌ Unchanged Files

* `RssAgent`
* `CryptoRiskAgent`
* `Sentiment` enum
* Controller

---

### 🧠 Clear Responsibility Split (Agentic AI)

| Layer    | Responsibility                       |
| -------- | ------------------------------------ |
| RSS Tool | Observes the world (data collection) |
| LLM      | Understands semantics                |
| Agent    | Makes decisions                      |
| Enum     | Encodes domain rules                 |

👉 **The LLM never decides the final risk score**.

---

## 📊 Sentiment → Risk Score Mapping

Example mapping:

```text
POSITIVE → 20
NEUTRAL  → 50
NEGATIVE → 80
```

* The LLM outputs sentiment labels only
* Risk scoring remains a **domain rule**, not an AI decision

---

## ✅ Benefits After the Upgrade

* Correct interpretation of **bullish / bearish** news
* No false positives from keyword matching
* Easy extension to multi-agent systems:

    * Fear & Greed Index Agent
    * Price Volatility Agent
    * On-chain Data Agent

---

## 🔜 Next Possible Versions

* Version 3: Multi-agent voting (RSS + Fear & Greed + Price)
* Version 4: Confidence-weighted sentiment aggregation
* Version 5: Local LLM support (Ollama)

---

## 🏁 Conclusion

> **RSS = Observation**
> **LLM = Understanding**
> **Agent = Decision**
> **Enum = Rule**

This evolution demonstrates a **clean, production-friendly Agentic AI architecture** built incrementally on top of a Spring Boot system.
