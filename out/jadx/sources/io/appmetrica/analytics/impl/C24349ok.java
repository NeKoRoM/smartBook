package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ok */
/* JADX INFO: loaded from: classes.dex */
public final class C24349ok implements InterfaceC24325nm {

    /* JADX INFO: renamed from: d */
    public static final long f165488d = TimeUnit.SECONDS.toMillis(20);

    /* JADX INFO: renamed from: a */
    public final Context f165489a;

    /* JADX INFO: renamed from: b */
    public final PermissionExtractor f165490b;

    /* JADX INFO: renamed from: c */
    public final CachedDataProvider.CachedData f165491c;

    public C24349ok(Context context) {
        long j3 = f165488d;
        this.f165491c = new CachedDataProvider.CachedData(j3, j3, "sim-info");
        this.f165489a = context;
        this.f165490b = C24235ka.m145367h().m145376g();
    }

    /* JADX INFO: renamed from: b */
    public final C24219jk m145635b() {
        return new C24219jk((Integer) SystemServiceUtils.accessSystemServiceByNameSafely(this.f165489a, "phone", "getting SimMcc", "TelephonyManager", new C24245kk()), (Integer) SystemServiceUtils.accessSystemServiceByNameSafely(this.f165489a, "phone", "getting SimMnc", "TelephonyManager", new C24271lk()), ((Boolean) SystemServiceUtils.accessSystemServiceByNameSafelyOrDefault(this.f165489a, "phone", "getting NetworkRoaming", "TelephonyManager", Boolean.FALSE, new C24323nk(this))).booleanValue(), (String) SystemServiceUtils.accessSystemServiceByNameSafely(this.f165489a, "phone", "getting SimOperatorName", "TelephonyManager", new C24297mk()));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0011, B:12:0x001c, B:14:0x002f, B:16:0x0037, B:18:0x0043, B:19:0x004c, B:21:0x0052, B:22:0x005a, B:23:0x0061), top: B:28:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0011, B:12:0x001c, B:14:0x002f, B:16:0x0037, B:18:0x0043, B:19:0x004c, B:21:0x0052, B:22:0x005a, B:23:0x0061), top: B:28:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0011, B:12:0x001c, B:14:0x002f, B:16:0x0037, B:18:0x0043, B:19:0x004c, B:21:0x0052, B:22:0x005a, B:23:0x0061), top: B:28:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0011, B:12:0x001c, B:14:0x002f, B:16:0x0037, B:18:0x0043, B:19:0x004c, B:21:0x0052, B:22:0x005a, B:23:0x0061), top: B:28:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0011, B:12:0x001c, B:14:0x002f, B:16:0x0037, B:18:0x0043, B:19:0x004c, B:21:0x0052, B:22:0x005a, B:23:0x0061), top: B:28:0x0001 }] */
    @Override // io.appmetrica.analytics.impl.InterfaceC24325nm
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final synchronized List<C24219jk> mo145599a() {
        ArrayList arrayList;
        List<C24219jk> list;
        try {
            List<C24219jk> list2 = (List) this.f165491c.getData();
            if (list2 != null) {
                boolean zIsEmpty = list2.isEmpty();
                list = list2;
                if (zIsEmpty) {
                    list = list2;
                    if (this.f165491c.shouldUpdateData()) {
                        arrayList = new ArrayList();
                        if (C24235ka.f165164C.f165187u.m145331a().f164910n.f166053d) {
                            if (AndroidUtils.isApiAchieved(23)) {
                                if (this.f165490b.hasPermission(this.f165489a, "android.permission.READ_PHONE_STATE")) {
                                    arrayList.addAll(C24375pk.m145671a(this.f165489a));
                                }
                                if (arrayList.size() == 0) {
                                    arrayList.add(m145635b());
                                }
                            } else {
                                arrayList.add(m145635b());
                            }
                        }
                        this.f165491c.setData(arrayList);
                        list = arrayList;
                    }
                }
            } else {
                arrayList = new ArrayList();
                if (C24235ka.f165164C.f165187u.m145331a().f164910n.f166053d) {
                    if (AndroidUtils.isApiAchieved(23)) {
                        if (this.f165490b.hasPermission(this.f165489a, "android.permission.READ_PHONE_STATE")) {
                            arrayList.addAll(C24375pk.m145671a(this.f165489a));
                        }
                        if (arrayList.size() == 0) {
                            arrayList.add(m145635b());
                        }
                    } else {
                        arrayList.add(m145635b());
                    }
                }
                this.f165491c.setData(arrayList);
                list = arrayList;
            }
        } catch (Throwable th) {
            throw th;
        }
        return list;
    }
}
