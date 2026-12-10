package com.google.firebase.database.android;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.auth.internal.IdTokenListener;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public class AndroidAuthTokenProvider implements TokenProvider {

    /* JADX INFO: renamed from: a */
    private final Deferred f90033a;

    /* JADX INFO: renamed from: b */
    private final AtomicReference f90034b = new AtomicReference();

    public AndroidAuthTokenProvider(Deferred deferred) {
        this.f90033a = deferred;
        deferred.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.database.android.h
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            /* JADX INFO: renamed from: a */
            public final void mo82570a(Provider provider) {
                this.f90069a.m83769k(provider);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private static boolean m83765g(Exception exc) {
        return (exc instanceof FirebaseApiNotAvailableException) || (exc instanceof FirebaseNoSignedInUserException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m83766h(final ExecutorService executorService, final TokenProvider.TokenChangeListener tokenChangeListener, Provider provider) {
        ((InternalAuthProvider) provider.get()).m82439b(new IdTokenListener() { // from class: com.google.firebase.database.android.k
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m83767i(TokenProvider.GetTokenCompletionListener getTokenCompletionListener, GetTokenResult getTokenResult) {
        getTokenCompletionListener.onSuccess(getTokenResult.m82437a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m83768j(TokenProvider.GetTokenCompletionListener getTokenCompletionListener, Exception exc) {
        if (m83765g(exc)) {
            getTokenCompletionListener.onSuccess(null);
        } else {
            getTokenCompletionListener.onError(exc.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void m83769k(Provider provider) {
        this.f90034b.set((InternalAuthProvider) provider.get());
    }

    @Override // com.google.firebase.database.core.TokenProvider
    /* JADX INFO: renamed from: a */
    public void mo83759a(final ExecutorService executorService, final TokenProvider.TokenChangeListener tokenChangeListener) {
        this.f90033a.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.database.android.g
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            /* JADX INFO: renamed from: a */
            public final void mo82570a(Provider provider) {
                AndroidAuthTokenProvider.m83766h(executorService, tokenChangeListener, provider);
            }
        });
    }

    @Override // com.google.firebase.database.core.TokenProvider
    /* JADX INFO: renamed from: b */
    public void mo83760b(boolean z2, final TokenProvider.GetTokenCompletionListener getTokenCompletionListener) {
        InternalAuthProvider internalAuthProvider = (InternalAuthProvider) this.f90034b.get();
        if (internalAuthProvider != null) {
            internalAuthProvider.m82438a(z2).addOnSuccessListener(new OnSuccessListener() { // from class: com.google.firebase.database.android.i
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    AndroidAuthTokenProvider.m83767i(getTokenCompletionListener, (GetTokenResult) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.google.firebase.database.android.j
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    AndroidAuthTokenProvider.m83768j(getTokenCompletionListener, exc);
                }
            });
        } else {
            getTokenCompletionListener.onSuccess(null);
        }
    }
}
