package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.YandexMetrica;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.U3 */
/* JADX INFO: loaded from: classes14.dex */
public class C20346U3 implements Parcelable {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final ContentValues f146394a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private ResultReceiver f146395b;

    /* JADX INFO: renamed from: c */
    public static final String f146393c = UUID.randomUUID().toString();
    public static final Parcelable.Creator<C20346U3> CREATOR = new a();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.U3$a */
    class a implements Parcelable.Creator<C20346U3> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20346U3 createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle(ResultReceiverC20847n0.class.getClassLoader());
            return new C20346U3((ContentValues) bundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT"), (ResultReceiver) bundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER"));
        }

        @Override // android.os.Parcelable.Creator
        public C20346U3[] newArray(int i3) {
            return new C20346U3[i3];
        }
    }

    public C20346U3(@NonNull ContentValues contentValues, @Nullable ResultReceiver resultReceiver) {
        this.f146394a = contentValues == null ? new ContentValues() : contentValues;
        this.f146395b = resultReceiver;
    }

    public C20346U3(Context context, @Nullable ResultReceiver resultReceiver) {
        ContentValues contentValues = new ContentValues();
        this.f146394a = contentValues;
        contentValues.put("PROCESS_CFG_PROCESS_ID", Integer.valueOf(Process.myPid()));
        contentValues.put("PROCESS_CFG_PROCESS_SESSION_ID", f146393c);
        contentValues.put("PROCESS_CFG_SDK_API_LEVEL", Integer.valueOf(YandexMetrica.getLibraryApiLevel()));
        contentValues.put("PROCESS_CFG_PACKAGE_NAME", context.getPackageName());
        this.f146395b = resultReceiver;
    }

    public C20346U3(C20346U3 c20346u3) {
        synchronized (c20346u3) {
            this.f146394a = new ContentValues(c20346u3.f146394a);
            this.f146395b = c20346u3.f146395b;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C20346U3 m131426a(Bundle bundle) {
        if (bundle != null) {
            try {
                return (C20346U3) bundle.getParcelable("PROCESS_CFG_OBJ");
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m131427a(@NonNull C21199l c21199l) {
        if (C20345U2.m131418a((Object) c21199l.f149434c)) {
            String str = c21199l.f149434c;
            synchronized (this) {
                this.f146394a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
            }
            synchronized (this) {
                this.f146394a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", "api");
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Map<String, String> m131428a() {
        return C21166ym.m133497d(this.f146394a.getAsString("PROCESS_CFG_CLIDS"));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131429a(@Nullable String str) {
        this.f146394a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131430a(@Nullable List<String> list) {
        this.f146394a.put("PROCESS_CFG_CUSTOM_HOSTS", C21166ym.m133493c(list));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131431a(@Nullable Map<String, String> map) {
        this.f146394a.put("PROCESS_CFG_CLIDS", C21166ym.m133504g(map));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public List<String> m131432b() {
        String asString = this.f146394a.getAsString("PROCESS_CFG_CUSTOM_HOSTS");
        if (TextUtils.isEmpty(asString)) {
            return null;
        }
        return C21166ym.m133495c(asString);
    }

    /* JADX INFO: renamed from: b */
    public void m131433b(@Nullable C21199l c21199l) {
        synchronized (this) {
            try {
                if (C20345U2.m131418a((Object) c21199l.f149435d)) {
                    List list = c21199l.f149435d;
                    synchronized (this) {
                        this.f146394a.put("PROCESS_CFG_CUSTOM_HOSTS", C21166ym.m133493c((List<String>) list));
                    }
                }
                if (C20345U2.m131418a((Object) c21199l.f149433b)) {
                    Map<String, String> mapM133506i = C21166ym.m133506i(c21199l.f149433b);
                    synchronized (this) {
                        this.f146394a.put("PROCESS_CFG_CLIDS", C21166ym.m133504g(mapM133506i));
                    }
                }
                m131427a(c21199l);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m131434b(@Nullable String str) {
        this.f146394a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", str);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public ResultReceiver m131435c() {
        return this.f146395b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public String m131436d() {
        return this.f146394a.getAsString("PROCESS_CFG_DISTRIBUTION_REFERRER");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public String m131437e() {
        return this.f146394a.getAsString("PROCESS_CFG_INSTALL_REFERRER_SOURCE");
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public String m131438f() {
        return this.f146394a.getAsString("PROCESS_CFG_PACKAGE_NAME");
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public Integer m131439g() {
        return this.f146394a.getAsInteger("PROCESS_CFG_PROCESS_ID");
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public String m131440h() {
        return this.f146394a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
    }

    /* JADX INFO: renamed from: i */
    public int m131441i() {
        return this.f146394a.getAsInteger("PROCESS_CFG_SDK_API_LEVEL").intValue();
    }

    /* JADX INFO: renamed from: j */
    public boolean m131442j() {
        return this.f146394a.containsKey("PROCESS_CFG_CUSTOM_HOSTS");
    }

    public String toString() {
        return "ProcessConfiguration{mParamsMapping=" + this.f146394a + ", mDataResultReceiver=" + this.f146395b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT", this.f146394a);
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER", this.f146395b);
        parcel.writeBundle(bundle);
    }
}
