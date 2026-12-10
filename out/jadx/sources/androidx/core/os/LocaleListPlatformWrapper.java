package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
final class LocaleListPlatformWrapper implements LocaleListInterface {

    /* JADX INFO: renamed from: a */
    private final LocaleList f35698a;

    LocaleListPlatformWrapper(Object obj) {
        this.f35698a = AbstractC1995d.m27487a(obj);
    }

    @Override // androidx.core.os.LocaleListInterface
    /* JADX INFO: renamed from: a */
    public String mo27454a() {
        return this.f35698a.toLanguageTags();
    }

    public boolean equals(Object obj) {
        return this.f35698a.equals(((LocaleListInterface) obj).getLocaleList());
    }

    @Override // androidx.core.os.LocaleListInterface
    public Locale get(int i3) {
        return this.f35698a.get(i3);
    }

    @Override // androidx.core.os.LocaleListInterface
    public Object getLocaleList() {
        return this.f35698a;
    }

    public int hashCode() {
        return this.f35698a.hashCode();
    }

    @Override // androidx.core.os.LocaleListInterface
    public boolean isEmpty() {
        return this.f35698a.isEmpty();
    }

    @Override // androidx.core.os.LocaleListInterface
    public int size() {
        return this.f35698a.size();
    }

    public String toString() {
        return this.f35698a.toString();
    }
}
