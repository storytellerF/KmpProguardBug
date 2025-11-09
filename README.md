```shell
./gradlew :composeApp:runRelease --no-daemon
```

> Task :composeApp:runRelease FAILED
Exception in thread "main" java.lang.SecurityException: SHA-256 digest error for org/bouncycastle/jcajce/provider/config/ConfigurableProvider.class
at java.base/sun.security.util.ManifestEntryVerifier.verify(ManifestEntryVerifier.java:254)
at java.base/java.util.jar.JarVerifier.processEntry(JarVerifier.java:248)
at java.base/java.util.jar.JarVerifier.update(JarVerifier.java:235)
at java.base/java.util.jar.JarVerifier$VerifierStream.read(JarVerifier.java:453)
at java.base/jdk.internal.loader.Resource.getBytes(Resource.java:126)
at java.base/jdk.internal.loader.URLClassPath$JarLoader$2.getBytes(URLClassPath.java:877)
at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(BuiltinClassLoader.java:859)
at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(BuiltinClassLoader.java:760)
at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(BuiltinClassLoader.java:681)
at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:639)
at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:526)
at java.base/java.lang.ClassLoader.defineClass1(Native Method)
at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1027)
at java.base/java.security.SecureClassLoader.defineClass(SecureClassLoader.java:150)
at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(BuiltinClassLoader.java:862)
at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(BuiltinClassLoader.java:760)
at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(BuiltinClassLoader.java:681)
at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:639)
at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:526)
at org.example.project.MainKt.main(Unknown Source)