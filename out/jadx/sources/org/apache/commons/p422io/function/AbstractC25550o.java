package org.apache.commons.p422io.function;

/* JADX INFO: renamed from: org.apache.commons.io.function.o */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC25550o {
    /* JADX INFO: renamed from: a */
    public static void m162589a(IOBaseStream iOBaseStream) {
        iOBaseStream.mo162523C().close();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m162590b(IOBaseStream iOBaseStream) {
        return iOBaseStream.mo162523C().isParallel();
    }

    /* JADX INFO: renamed from: c */
    public static IOIterator m162591c(IOBaseStream iOBaseStream) {
        return IOIteratorAdapter.m162529a(iOBaseStream.mo162523C().iterator());
    }

    /* JADX INFO: renamed from: d */
    public static IOBaseStream m162592d(IOBaseStream iOBaseStream, final IORunnable iORunnable) {
        return iOBaseStream.mo162525X(iOBaseStream.mo162523C().onClose(new Runnable() { // from class: org.apache.commons.io.function.n
            @Override // java.lang.Runnable
            public final void run() {
                Erase.m162522c(iORunnable);
            }
        }));
    }

    /* JADX INFO: renamed from: e */
    public static IOBaseStream m162593e(IOBaseStream iOBaseStream) {
        return iOBaseStream.isParallel() ? iOBaseStream : iOBaseStream.mo162525X(iOBaseStream.mo162523C().parallel());
    }

    /* JADX INFO: renamed from: f */
    public static IOBaseStream m162594f(IOBaseStream iOBaseStream) {
        return iOBaseStream.isParallel() ? iOBaseStream.mo162525X(iOBaseStream.mo162523C().sequential()) : iOBaseStream;
    }

    /* JADX INFO: renamed from: g */
    public static IOSpliterator m162595g(IOBaseStream iOBaseStream) {
        return IOSpliteratorAdapter.m162533c(iOBaseStream.mo162523C().spliterator());
    }

    /* JADX INFO: renamed from: h */
    public static IOBaseStream m162596h(IOBaseStream iOBaseStream) {
        return iOBaseStream.mo162525X(iOBaseStream.mo162523C().unordered());
    }
}
