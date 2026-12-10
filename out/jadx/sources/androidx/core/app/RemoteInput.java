package androidx.core.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteInput {

    /* JADX INFO: renamed from: a */
    private final String f35363a;

    /* JADX INFO: renamed from: b */
    private final CharSequence f35364b;

    /* JADX INFO: renamed from: c */
    private final CharSequence[] f35365c;

    /* JADX INFO: renamed from: d */
    private final boolean f35366d;

    /* JADX INFO: renamed from: e */
    private final int f35367e;

    /* JADX INFO: renamed from: f */
    private final Bundle f35368f;

    /* JADX INFO: renamed from: g */
    private final Set f35369g;

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api20Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26848a(Object obj, Intent intent, Bundle bundle) {
            android.app.RemoteInput.addResultsToIntent((android.app.RemoteInput[]) obj, intent, bundle);
        }

        /* JADX INFO: renamed from: b */
        public static android.app.RemoteInput m26849b(RemoteInput remoteInput) {
            Set setM26841d;
            android.app.RemoteInput.Builder builderAddExtras = new android.app.RemoteInput.Builder(remoteInput.m26846i()).setLabel(remoteInput.m26845h()).setChoices(remoteInput.m26842e()).setAllowFreeFormInput(remoteInput.m26840c()).addExtras(remoteInput.m26844g());
            if (Build.VERSION.SDK_INT >= 26 && (setM26841d = remoteInput.m26841d()) != null) {
                Iterator it = setM26841d.iterator();
                while (it.hasNext()) {
                    Api26Impl.m26854d(builderAddExtras, (String) it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                Api29Impl.m26858b(builderAddExtras, remoteInput.m26843f());
            }
            return builderAddExtras.build();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Bundle m26850c(Intent intent) {
            return android.app.RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26851a(RemoteInput remoteInput, Intent intent, Map<String, Uri> map) {
            android.app.RemoteInput.addDataResultToIntent(RemoteInput.m26838a(remoteInput), intent, map);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Set<String> m26852b(Object obj) {
            return ((android.app.RemoteInput) obj).getAllowedDataTypes();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Map<String, Uri> m26853c(Intent intent, String str) {
            return android.app.RemoteInput.getDataResultsFromIntent(intent, str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static android.app.RemoteInput.Builder m26854d(android.app.RemoteInput.Builder builder, String str, boolean z2) {
            return builder.setAllowDataType(str, z2);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m26855a(Intent intent) {
            return android.app.RemoteInput.getResultsSource(intent);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m26856b(Intent intent, int i3) {
            android.app.RemoteInput.setResultsSource(intent, i3);
        }
    }

    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m26857a(Object obj) {
            return ((android.app.RemoteInput) obj).getEditChoicesBeforeSending();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static android.app.RemoteInput.Builder m26858b(android.app.RemoteInput.Builder builder, int i3) {
            return builder.setEditChoicesBeforeSending(i3);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Builder {
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface EditChoicesBeforeSending {
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Source {
    }

    RemoteInput(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z2, int i3, Bundle bundle, Set set) {
        this.f35363a = str;
        this.f35364b = charSequence;
        this.f35365c = charSequenceArr;
        this.f35366d = z2;
        this.f35367e = i3;
        this.f35368f = bundle;
        this.f35369g = set;
        if (m26843f() == 2 && !m26840c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    /* JADX INFO: renamed from: a */
    static android.app.RemoteInput m26838a(RemoteInput remoteInput) {
        return Api20Impl.m26849b(remoteInput);
    }

    /* JADX INFO: renamed from: b */
    static android.app.RemoteInput[] m26839b(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
        for (int i3 = 0; i3 < remoteInputArr.length; i3++) {
            remoteInputArr2[i3] = m26838a(remoteInputArr[i3]);
        }
        return remoteInputArr2;
    }

    /* JADX INFO: renamed from: c */
    public boolean m26840c() {
        return this.f35366d;
    }

    /* JADX INFO: renamed from: d */
    public Set m26841d() {
        return this.f35369g;
    }

    /* JADX INFO: renamed from: e */
    public CharSequence[] m26842e() {
        return this.f35365c;
    }

    /* JADX INFO: renamed from: f */
    public int m26843f() {
        return this.f35367e;
    }

    /* JADX INFO: renamed from: g */
    public Bundle m26844g() {
        return this.f35368f;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m26845h() {
        return this.f35364b;
    }

    /* JADX INFO: renamed from: i */
    public String m26846i() {
        return this.f35363a;
    }

    /* JADX INFO: renamed from: j */
    public boolean m26847j() {
        return (m26840c() || (m26842e() != null && m26842e().length != 0) || m26841d() == null || m26841d().isEmpty()) ? false : true;
    }
}
