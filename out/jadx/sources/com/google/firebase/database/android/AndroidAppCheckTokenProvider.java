package com.google.firebase.database.android;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.appcheck.interop.AppCheckTokenListener;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class AndroidAppCheckTokenProvider implements TokenProvider {

    /* JADX INFO: renamed from: a */
    private final Deferred f90031a;

    /* JADX INFO: renamed from: b */
    private final AtomicReference f90032b = new AtomicReference();

    public AndroidAppCheckTokenProvider(Deferred deferred) {
        this.f90031a = deferred;
        deferred.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.database.android.a
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            /* JADX INFO: renamed from: a */
            public final void mo82570a(Provider provider) {
                this.f90058a.m83758n(provider);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m83753i(TokenProvider.TokenChangeListener tokenChangeListener, AppCheckTokenResult appCheckTokenResult) {
        tokenChangeListener.mo84264a(appCheckTokenResult.mo82377b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m83754j(ExecutorService executorService, final TokenProvider.TokenChangeListener tokenChangeListener, final AppCheckTokenResult appCheckTokenResult) {
        executorService.execute(new Runnable() { // from class: com.google.firebase.database.android.f
            @Override // java.lang.Runnable
            public final void run() {
                AndroidAppCheckTokenProvider.m83753i(tokenChangeListener, appCheckTokenResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m83755k(final ExecutorService executorService, final TokenProvider.TokenChangeListener tokenChangeListener, Provider provider) {
        ((InteropAppCheckTokenProvider) provider.get()).mo82403b(new AppCheckTokenListener() { // from class: com.google.firebase.database.android.c
            @Override // com.google.firebase.appcheck.interop.AppCheckTokenListener
            /* JADX INFO: renamed from: a */
            public final void mo82436a(AppCheckTokenResult appCheckTokenResult) {
                AndroidAppCheckTokenProvider.m83754j(executorService, tokenChangeListener, appCheckTokenResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m83756l(TokenProvider.GetTokenCompletionListener getTokenCompletionListener, AppCheckTokenResult appCheckTokenResult) {
        getTokenCompletionListener.onSuccess(appCheckTokenResult.mo82377b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m83757m(TokenProvider.GetTokenCompletionListener getTokenCompletionListener, Exception exc) {
        getTokenCompletionListener.onError(exc.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m83758n(Provider provider) {
        this.f90032b.set((InteropAppCheckTokenProvider) provider.get());
    }

    @Override // com.google.firebase.database.core.TokenProvider
    /* JADX INFO: renamed from: a */
    public void mo83759a(final ExecutorService executorService, final TokenProvider.TokenChangeListener tokenChangeListener) {
        this.f90031a.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.database.android.b
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            /* JADX INFO: renamed from: a */
            public final void mo82570a(Provider provider) {
                AndroidAppCheckTokenProvider.m83755k(executorService, tokenChangeListener, provider);
            }
        });
    }

    @Override // com.google.firebase.database.core.TokenProvider
    /* JADX INFO: renamed from: b */
    public void mo83760b(boolean z2, final TokenProvider.GetTokenCompletionListener getTokenCompletionListener) {
        InteropAppCheckTokenProvider interopAppCheckTokenProvider = (InteropAppCheckTokenProvider) this.f90032b.get();
        if (interopAppCheckTokenProvider != null) {
            interopAppCheckTokenProvider.mo82402a(z2).addOnSuccessListener(new OnSuccessListener() { // from class: com.google.firebase.database.android.d
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    AndroidAppCheckTokenProvider.m83756l(getTokenCompletionListener, (AppCheckTokenResult) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.google.firebase.database.android.e
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    AndroidAppCheckTokenProvider.m83757m(getTokenCompletionListener, exc);
                }
            });
        } else {
            getTokenCompletionListener.onSuccess(null);
        }
    }
}
