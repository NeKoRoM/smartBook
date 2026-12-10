package androidx.core.os;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes11.dex */
public final class HandlerCompat {

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static class Api28Impl {
        /* JADX INFO: renamed from: a */
        public static Handler m27435a(Looper looper) {
            return Handler.createAsync(looper);
        }

        /* JADX INFO: renamed from: b */
        public static boolean m27436b(Handler handler, Runnable runnable, Object obj, long j3) {
            return handler.postDelayed(runnable, obj, j3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api29Impl {
    }

    /* JADX INFO: renamed from: a */
    public static Handler m27433a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m27435a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e5) {
            e = e5;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m27434b(Handler handler, Runnable runnable, Object obj, long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m27436b(handler, runnable, obj, j3);
        }
        Message messageObtain = Message.obtain(handler, runnable);
        messageObtain.obj = obj;
        return handler.sendMessageDelayed(messageObtain, j3);
    }
}
