
## Bloop not recognizing individual Junit 5/6 test methods 



Steps to reproduce:
1. Bloop:
    - Build Bloop locally (clone https://github.com/scalacenter/bloop and `sbt publishLocal`)
    - Note the version generated at `ls ~/.ivy2/local/ch.epfl.scala/bloop-backend_2.12/`.
2. Clone this repository and open it on VSCode with Metals enabled (used Metals extension 1.66.0, Metals server 1.6.7+41-335bd931-SNAPSHOT)
4. After Metals finishes importing the project, some config files will be generated. Edit `.scala-build/ide-options-v2.json` with the following content:
```json
{
    "compilationServer": {
        "bloopVersion": "<version>" // the Bloop version you got from step 1
    }
}
```

5. Go to VSCode Metals tab -> Clean and restart build server. VSCode will now recognize JUnit Jupiter tests, but only at the class level:

<img src="./screenshot.webp" />

