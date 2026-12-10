package com.google.firebase.storage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.appcheck.interop.AppCheckTokenListener;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.emulators.EmulatedServiceSettings;
import com.google.firebase.inject.Provider;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseStorage {

    /* JADX INFO: renamed from: a */
    private final FirebaseApp f92383a;

    /* JADX INFO: renamed from: b */
    private final Provider f92384b;

    /* JADX INFO: renamed from: c */
    private final Provider f92385c;

    /* JADX INFO: renamed from: d */
    private final String f92386d;

    /* JADX INFO: renamed from: e */
    private long f92387e;

    /* JADX INFO: renamed from: f */
    private EmulatedServiceSettings f92388f;

    /* JADX INFO: renamed from: com.google.firebase.storage.FirebaseStorage$1 */
    class C122341 implements AppCheckTokenListener {
        @Override // com.google.firebase.appcheck.interop.AppCheckTokenListener
        /* JADX INFO: renamed from: a */
        public void mo82436a(AppCheckTokenResult appCheckTokenResult) {
        }
    }

    /* JADX INFO: renamed from: d */
    private String m86852d() {
        return this.f92386d;
    }

    /* JADX INFO: renamed from: h */
    private StorageReference m86853h(Uri uri) {
        Preconditions.checkNotNull(uri, "uri must not be null");
        String strM86852d = m86852d();
        Preconditions.checkArgument(TextUtils.isEmpty(strM86852d) || uri.getAuthority().equalsIgnoreCase(strM86852d), "The supplied bucketname does not match the storage bucket of the current instance.");
        return new StorageReference(uri, this);
    }

    /* JADX INFO: renamed from: a */
    public FirebaseApp m86854a() {
        return this.f92383a;
    }

    /* JADX INFO: renamed from: b */
    InteropAppCheckTokenProvider m86855b() {
        Provider provider = this.f92385c;
        if (provider != null) {
            return (InteropAppCheckTokenProvider) provider.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    InternalAuthProvider m86856c() {
        Provider provider = this.f92384b;
        if (provider != null) {
            return (InternalAuthProvider) provider.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    EmulatedServiceSettings m86857e() {
        return this.f92388f;
    }

    /* JADX INFO: renamed from: f */
    public long m86858f() {
        return this.f92387e;
    }

    /* JADX INFO: renamed from: g */
    public StorageReference m86859g() {
        if (TextUtils.isEmpty(m86852d())) {
            throw new IllegalStateException("FirebaseApp was not initialized with a bucket name.");
        }
        return m86853h(new Uri.Builder().scheme("gs").authority(m86852d()).path(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH).build());
    }

    /* JADX INFO: renamed from: i */
    public StorageReference m86860i(String str) {
        Preconditions.checkArgument(!TextUtils.isEmpty(str), "location must not be null or empty");
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("gs://") || lowerCase.startsWith("https://") || lowerCase.startsWith("http://")) {
            throw new IllegalArgumentException("location should not be a full URL.");
        }
        return m86859g().m86912b(str);
    }
}
