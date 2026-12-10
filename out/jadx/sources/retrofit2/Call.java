package retrofit2;

import okhttp3.Request;

/* JADX INFO: loaded from: classes5.dex */
public interface Call<T> extends Cloneable {
    void cancel();

    /* JADX INFO: renamed from: clone */
    Call mo168760clone();

    Response execute();

    boolean isCanceled();

    /* JADX INFO: renamed from: k */
    void mo165438k(Callback callback);

    Request request();
}
