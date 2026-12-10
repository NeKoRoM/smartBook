package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n0 */
/* JADX INFO: loaded from: classes12.dex */
@SuppressLint({"ParcelCreator"})
public class ResultReceiverC20847n0 extends ResultReceiver {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f148230b = 0;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final a f148231a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo130541a(int i3, @NonNull Bundle bundle);
    }

    public ResultReceiverC20847n0(Handler handler, @NonNull a aVar) {
        super(handler);
        this.f148231a = aVar;
    }

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int i3, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.setClassLoader(C20065Il.class.getClassLoader());
        this.f148231a.mo130541a(i3, bundle);
    }
}
