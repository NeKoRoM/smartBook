package com.yandex.metrica.appsetid;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.appsetid.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19778b implements InterfaceC19780d {

    /* JADX INFO: renamed from: a */
    private final Object f144535a = new Object();

    /* JADX INFO: renamed from: b */
    private final List f144536b = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.metrica.appsetid.b$a */
    /* JADX INFO: loaded from: classes9.dex */
    static final class a<TResult> implements OnCompleteListener<AppSetIdInfo> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC19777a f144538b;

        a(InterfaceC19777a interfaceC19777a) {
            this.f144538b = interfaceC19777a;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<AppSetIdInfo> it) {
            EnumC19779c enumC19779c;
            synchronized (C19778b.this.f144535a) {
                List list = C19778b.this.f144536b;
                C19778b c19778b = C19778b.this;
                if (list == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
                }
                TypeIntrinsics.m151797a(list).remove(c19778b);
            }
            Intrinsics.m151743i(it, "it");
            if (!it.isSuccessful()) {
                this.f144538b.mo129908a(it.getException());
                return;
            }
            InterfaceC19777a interfaceC19777a = this.f144538b;
            AppSetIdInfo result = it.getResult();
            Intrinsics.m151743i(result, "it.result");
            String id = result.getId();
            C19778b c19778b2 = C19778b.this;
            AppSetIdInfo result2 = it.getResult();
            Intrinsics.m151743i(result2, "it.result");
            int scope = result2.getScope();
            c19778b2.getClass();
            if (scope != 1) {
                enumC19779c = scope != 2 ? EnumC19779c.UNKNOWN : EnumC19779c.DEVELOPER;
            } else {
                enumC19779c = EnumC19779c.APP;
            }
            interfaceC19777a.mo129907a(id, enumC19779c);
        }
    }

    @Override // com.yandex.metrica.appsetid.InterfaceC19780d
    /* JADX INFO: renamed from: a */
    public void mo129911a(Context context, InterfaceC19777a interfaceC19777a) {
        AppSetIdClient client = AppSet.getClient(context);
        Intrinsics.m151743i(client, "AppSet.getClient(context)");
        Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
        Intrinsics.m151743i(appSetIdInfo, "client.appSetIdInfo");
        a aVar = new a(interfaceC19777a);
        synchronized (this.f144535a) {
            this.f144536b.add(aVar);
        }
        appSetIdInfo.addOnCompleteListener(aVar);
    }
}
