public class _1双亲委派模型 {
    public static void main(String[] args) {
        // 双亲委派模型：类加载器逐级向上传递让父类加载器加载，如果不行，就依次打回自己处理

        // 系统类加载器（System classloader），用户的类加载器 -----  AppClassLoader
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        System.out.println(systemClassLoader);
        // 平台类加载器(Platform classloader)，逻辑上是系统类加载器的父类加载器 ---- PlatformClassLoader
        ClassLoader platformClassLoader = systemClassLoader.getParent();
        System.out.println(platformClassLoader);
        // 启动类加载器，逻辑上最顶层类加载器 -----null
        ClassLoader parent = platformClassLoader.getParent();
        System.out.println(parent);
    }
}
