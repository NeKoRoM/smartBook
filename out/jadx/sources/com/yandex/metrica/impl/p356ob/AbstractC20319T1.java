package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.InterfaceC20864nh;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC20319T1<T extends InterfaceC20864nh> {

    /* JADX INFO: renamed from: a */
    private String f146295a;

    /* JADX INFO: renamed from: d */
    private byte[] f146298d;

    /* JADX INFO: renamed from: e */
    private int f146299e;

    /* JADX INFO: renamed from: f */
    private byte[] f146300f;

    /* JADX INFO: renamed from: g */
    protected Map<String, List<String>> f146301g;

    /* JADX INFO: renamed from: i */
    private List<String> f146303i;

    /* JADX INFO: renamed from: j */
    @NonNull
    protected final T f146304j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private Long f146305k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private Integer f146306l;

    /* JADX INFO: renamed from: b */
    private int f146296b = 1;

    /* JADX INFO: renamed from: c */
    private final Map<String, List<String>> f146297c = new HashMap();

    /* JADX INFO: renamed from: h */
    private int f146302h = -1;

    /* JADX INFO: renamed from: m */
    @NonNull
    private b f146307m = b.EMPTY;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T1$a */
    /* JADX INFO: loaded from: classes13.dex */
    public enum a {
        REPORT,
        LOCATION,
        STARTUP,
        DIAGNOSTIC
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T1$b */
    /* JADX INFO: loaded from: classes9.dex */
    private enum b {
        EMPTY,
        PENDING,
        PREPARING,
        EXECUTING,
        SUCCESS,
        FAILED,
        SHOULD_NOT_EXECUTE,
        FINISHED,
        REMOVED
    }

    public AbstractC20319T1(@NonNull T t2) {
        this.f146304j = t2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x008a  */
    /* JADX INFO: renamed from: a */
    private boolean m131315a(@NonNull b... bVarArr) {
        Boolean boolValueOf;
        Boolean bool = Boolean.TRUE;
        b bVar = this.f146307m;
        int length = bVarArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            switch (bVarArr[i3]) {
                case EMPTY:
                    boolValueOf = null;
                    break;
                case PENDING:
                    boolValueOf = Boolean.valueOf(bVar == b.EMPTY);
                    break;
                case PREPARING:
                case SHOULD_NOT_EXECUTE:
                    if (bVar == b.PENDING) {
                        boolValueOf = Boolean.TRUE;
                    } else if (bVar == b.REMOVED) {
                        boolValueOf = Boolean.FALSE;
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case EXECUTING:
                    if (bVar == b.PREPARING || bVar == b.SUCCESS || bVar == b.FAILED) {
                        boolValueOf = Boolean.TRUE;
                    } else if (bVar == b.REMOVED) {
                        boolValueOf = Boolean.FALSE;
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case SUCCESS:
                case FAILED:
                    if (bVar == b.EXECUTING) {
                        boolValueOf = Boolean.TRUE;
                    } else if (bVar == b.REMOVED) {
                        boolValueOf = Boolean.FALSE;
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case FINISHED:
                    if (bVar == b.SUCCESS || bVar == b.FAILED || bVar == b.SHOULD_NOT_EXECUTE || bVar == b.PENDING || bVar == b.PREPARING || bVar == b.EXECUTING) {
                        boolValueOf = Boolean.TRUE;
                    } else if (bVar == b.REMOVED) {
                        boolValueOf = Boolean.FALSE;
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case REMOVED:
                    if (bVar == b.EMPTY) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(bVar != b.REMOVED);
                    }
                    break;
                default:
                    boolValueOf = Boolean.FALSE;
                    break;
            }
            if (!Boolean.TRUE.equals(boolValueOf)) {
                bool = boolValueOf;
                Boolean bool2 = Boolean.TRUE;
                bool2.equals(bool);
                return bool2.equals(bool);
            }
        }
        Boolean bool3 = Boolean.TRUE;
        bool3.equals(bool);
        return bool3.equals(bool);
    }

    /* JADX INFO: renamed from: A */
    public boolean mo130710A() {
        b bVar = this.f146307m;
        return (bVar == b.REMOVED || bVar == b.FINISHED || this.f146302h + 1 >= this.f146303i.size()) ? false : true;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo130632a() {
        return getClass().getName();
    }

    /* JADX INFO: renamed from: a */
    public void m131316a(int i3) {
        this.f146299e = i3;
    }

    /* JADX INFO: renamed from: a */
    protected void m131317a(long j3) {
        this.f146305k = Long.valueOf(j3);
        this.f146306l = Integer.valueOf(C20711i.m132243a(TimeUnit.MILLISECONDS.toSeconds(j3)));
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo130633a(@NonNull Uri.Builder builder);

    /* JADX INFO: renamed from: a */
    public void m131318a(@NonNull String str, @NonNull String... strArr) {
        this.f146297c.put(str, Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: a */
    public final void m131319a(@Nullable Throwable th) {
        b bVar = b.FAILED;
        if (m131315a(bVar)) {
            mo130635b(th);
            this.f146307m = bVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m131320a(List<String> list) {
        this.f146303i = list;
    }

    /* JADX INFO: renamed from: a */
    public void mo131321a(byte[] bArr) {
        this.f146296b = 2;
        this.f146298d = bArr;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public abstract a mo130634b();

    /* JADX INFO: renamed from: b */
    protected abstract void mo130635b(@Nullable Throwable th);

    /* JADX INFO: renamed from: b */
    public void m131322b(byte[] bArr) {
        this.f146300f = bArr;
    }

    /* JADX INFO: renamed from: c */
    public List<String> m131323c() {
        return this.f146303i;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public AbstractC20381Vd m131324d() {
        return new C20406Wd(this.f146295a);
    }

    /* JADX INFO: renamed from: e */
    public int m131325e() {
        return this.f146296b;
    }

    /* JADX INFO: renamed from: f */
    public Map<String, List<String>> m131326f() {
        return this.f146297c;
    }

    /* JADX INFO: renamed from: g */
    public byte[] m131327g() {
        return this.f146298d;
    }

    /* JADX INFO: renamed from: h */
    public int m131328h() {
        return this.f146299e;
    }

    /* JADX INFO: renamed from: i */
    public byte[] m131329i() {
        return this.f146300f;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public C19912Ci mo130636j() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public Long m131330k() {
        return this.f146305k;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public Integer m131331l() {
        return this.f146306l;
    }

    /* JADX INFO: renamed from: m */
    protected boolean m131332m() {
        return this.f146299e == 400;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m131333n() {
        b bVar = b.PREPARING;
        if (!m131315a(bVar)) {
            return false;
        }
        this.f146307m = bVar;
        return mo130637o();
    }

    /* JADX INFO: renamed from: o */
    protected abstract boolean mo130637o();

    /* JADX INFO: renamed from: p */
    public boolean mo131334p() {
        b bVar = b.EXECUTING;
        if (!m131315a(bVar)) {
            return false;
        }
        this.f146307m = bVar;
        int i3 = this.f146302h + 1;
        this.f146302h = i3;
        Uri.Builder builderBuildUpon = Uri.parse(this.f146303i.get(i3)).buildUpon();
        mo130633a(builderBuildUpon);
        this.f146295a = builderBuildUpon.build().toString();
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m131335q() {
        b bVar = b.SUCCESS;
        b bVar2 = b.FAILED;
        if (!m131315a(bVar, bVar2)) {
            return false;
        }
        boolean zMo130638r = mo130638r();
        if (zMo130638r) {
            this.f146307m = bVar;
        } else {
            this.f146307m = bVar2;
        }
        return zMo130638r;
    }

    /* JADX INFO: renamed from: r */
    protected abstract boolean mo130638r();

    /* JADX INFO: renamed from: s */
    public void mo130639s() {
        b bVar = b.SHOULD_NOT_EXECUTE;
        if (m131315a(bVar)) {
            this.f146307m = bVar;
        }
    }

    /* JADX INFO: renamed from: t */
    protected abstract void mo130640t();

    /* JADX INFO: renamed from: u */
    public final boolean m131336u() {
        b bVar = b.PENDING;
        if (!m131315a(bVar)) {
            return false;
        }
        boolean zMo131337v = mo131337v();
        this.f146307m = bVar;
        return zMo131337v;
    }

    /* JADX INFO: renamed from: v */
    protected boolean mo131337v() {
        return true;
    }

    /* JADX INFO: renamed from: w */
    public void mo131338w() {
        b bVar = b.FINISHED;
        if (m131315a(bVar)) {
            b bVar2 = this.f146307m;
            if (bVar2 == b.SUCCESS) {
                mo130640t();
            } else if (bVar2 == b.FAILED || bVar2 == b.SHOULD_NOT_EXECUTE) {
                mo130641y();
            }
            this.f146307m = bVar;
        }
    }

    /* JADX INFO: renamed from: x */
    public void mo131339x() {
        b bVar = b.REMOVED;
        if (m131315a(bVar)) {
            this.f146307m = bVar;
        }
    }

    /* JADX INFO: renamed from: y */
    protected void mo130641y() {
    }

    /* JADX INFO: renamed from: z */
    public boolean mo130642z() {
        return false;
    }
}
