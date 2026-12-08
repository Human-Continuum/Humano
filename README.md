Humano
===================
#### A local, trustworthy AI assistant in Java, part of Human Continuum.

> This is a Humanitarian Project for safety and related Human protocols only.

Human Continuum: preserving and advancing humanity across generations.

Humano aims to be a local AI assistant that people can trust: it runs on your machine, keeps your data there, answers from your own documents with citations, and says "I don't know" when the sources do not support an answer. It builds on [Thoughts-Of-Things](https://github.com/syamsathyan/Thoughts-Of-Things) (`tot-commons`), which it uses as a dependency.

Status
=====
Early. The data model exists and is tested. There is no tokenizer, embedding code, vector store or model runtime yet, so Humano cannot answer questions today.

What exists:
* `chat`: `Role`, `Message`, `Conversation` (immutable).
* `rag`: `Document`, `Chunk`, `Embedding`, `SearchResult`, `Citation`.
* `trust`: `ModelCard` (source, license and known limits of a model) and `Answer` (an answer cannot be marked grounded without a citation, and `Answer.unknown()` is the "I don't know" reply).
* Vectors and similarity search math come from `tot-commons` (`DenseVector`, using the JDK Vector API).

Plan
=====
1. **Core and retrieval:** tokenizer, an embedding interface, an in-memory vector store with cosine similarity search, and citations back to source passages.
2. **Model runtime:** run an existing open-weight model locally behind one interface, using a pure-Java engine such as [Jlama](https://github.com/tjake/Jlama) or [llama3.java](https://github.com/mukel/llama3.java), so no native code is needed. Which engine is not decided yet.
3. **Trust layer:** no network access during inference (enforced by a test), no telemetry, conversations stored in a plain format the user can read and delete, a visible system prompt and sources, a model card for every model, and an evaluation set for harmful requests, hallucination and privacy leakage run before each release.
4. **Learning code:** small from-scratch networks and a tiny transformer, kept for teaching and research. They are not the assistant.

Limits
=====
* Humano does not train large models. Training happens elsewhere, and Humano loads finished weights.
* Model weights have their own licenses. Check each one before bundling it, since some conflict with the terms of the license below.
* Trust features reduce risk and do not remove it. The training data of a model is outside Humano's control.

Requirements
=====
* JDK 22 or newer. Humano uses the JDK Vector API, an incubator module, through `tot-commons`, so anything that
  runs Humano code needs `--add-modules jdk.incubator.vector` (the Maven build sets this for tests).
* Maven 3.6.3 or newer (a Maven wrapper is included: `./mvnw`)
* `tot-commons` 5.0.0-SNAPSHOT, which is not in a Maven repository yet. Build and install it locally first:

```
cd ../thoughts-of-things
./mvnw clean install
```

Build
=====
```
./mvnw clean verify
```

Coordinates
=====
```xml
<dependency>
    <groupId>org.humancontinuum</groupId>
    <artifactId>humano</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</dependency>
```

The Java package is `org.humancontinuum.humano`.

License
=====
[Human Continuum Life License (HCLL) v1.0](https://github.com/Human-Continuum/human-continuum-life-license), see [LICENSE](LICENSE).

Free to use, modify and share, including commercially. Use for human rights abuse, environmental destruction and pollution, or serious banned criminal activity is prohibited, as is use by parties with a formal finding against them for those acts. Products built with Humano must carry the same license. This is a source-available license, not an OSI-approved open source license.
