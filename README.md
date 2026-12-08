Humano
===================
#### A minimal neural network and language model library, part of Human Continuum.

> This is a Humanitarian Project for safety and related Human protocols only.

Human Continuum: preserving and advancing humanity across generations.

Humano is a small, dependency-light Java library for learning how neural networks and language models work, from first principles. It builds on [Thoughts-Of-Things](https://github.com/syamsathyan/Thoughts-Of-Things) (`tot-commons`), which it uses as a dependency.

Status
=====
Early setup. There is no neural network code yet.

Planned scope
=====
* A core engine: matrices, stackable layers, activations, losses, optimizers, automatic differentiation, and saving and loading models.
* Simulations you can run and watch, starting with XOR.
* Learning modes: online learning from new data, self-supervised learning from unlabeled text, and reinforcement learning.
* Text: a tokenizer, embeddings and a small next-character model.
* Retrieval (RAG): text embeddings, a vector store and similarity search.
* A tiny GPT-style transformer.

This is a learning and research library. It runs on the CPU in plain Java, so the language models it can train are small.

Requirements
=====
* JDK 17 or newer
* Maven 3.6.3 or newer (a Maven wrapper is included: `./mvnw`)
* `tot-commons` 4.0.0, which is not in a Maven repository yet. Install it locally first, either from the
  [v4.0.0 release](https://github.com/syamsathyan/Thoughts-Of-Things/releases/tag/v4.0.0) jar:

```
mvn install:install-file -Dfile=tot-commons-4.0.0.jar -DgroupId=org.humancontinuum.tot -DartifactId=tot-commons -Dversion=4.0.0 -Dpackaging=jar
```

  or by building it from source:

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
