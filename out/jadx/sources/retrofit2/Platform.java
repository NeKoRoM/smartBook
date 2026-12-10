package retrofit2;

import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class Platform {

    /* JADX INFO: renamed from: a */
    static final Executor f187710a;

    /* JADX INFO: renamed from: b */
    static final Reflection f187711b;

    /* JADX INFO: renamed from: c */
    static final BuiltInFactories f187712c;

    static {
        String property = System.getProperty("java.vm.name");
        property.hashCode();
        if (property.equals("RoboVM")) {
            f187710a = null;
            f187711b = new Reflection();
            f187712c = new BuiltInFactories();
        } else {
            if (!property.equals("Dalvik")) {
                f187710a = null;
                f187711b = new Reflection.Java8();
                f187712c = new BuiltInFactories.Java8();
                return;
            }
            f187710a = new AndroidMainExecutor();
            if (Build.VERSION.SDK_INT >= 24) {
                f187711b = new Reflection.Android24();
                f187712c = new BuiltInFactories.Java8();
            } else {
                f187711b = new Reflection();
                f187712c = new BuiltInFactories();
            }
        }
    }
}
