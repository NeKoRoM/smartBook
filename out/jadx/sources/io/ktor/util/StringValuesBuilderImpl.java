package io.ktor.util;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010&\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\r0\u00160\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J \u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010!\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010\"J%\u0010&\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$H\u0016¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$H\u0016¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0019H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b-\u0010*J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b.\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u0010\u0015R,\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n018\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u00102\u001a\u0004\b3\u00104¨\u00065"}, m150671d2 = {"Lio/ktor/util/StringValuesBuilderImpl;", "Lio/ktor/util/StringValuesBuilder;", "", "caseInsensitiveName", "", "size", "<init>", "(ZI)V", "", "name", "", "i", "(Ljava/lang/String;)Ljava/util/List;", "", "a", "contains", "(Ljava/lang/String;)Z", "", "names", "()Ljava/util/Set;", "isEmpty", "()Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "value", "", "m", "(Ljava/lang/String;Ljava/lang/String;)V", "j", "(Ljava/lang/String;)Ljava/lang/String;", "f", "Lio/ktor/util/StringValues;", "stringValues", "e", "(Lio/ktor/util/StringValues;)V", "g", "", "values", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/Iterable;)V", "h", "l", "(Ljava/lang/String;)V", "clear", "()V", C13832nb.f102296q, "o", "Z", "c", "", "Ljava/util/Map;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/Map;", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class StringValuesBuilderImpl implements StringValuesBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean caseInsensitiveName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map values;

    public StringValuesBuilderImpl(boolean z2, int i3) {
        this.caseInsensitiveName = z2;
        this.values = z2 ? CollectionsKt.m148079a() : new LinkedHashMap(i3);
    }

    /* JADX INFO: renamed from: i */
    private final List m148146i(String name) {
        List list = (List) this.values.get(name);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        mo146977n(name);
        this.values.put(name, arrayList);
        return arrayList;
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: a */
    public List mo147279a(String name) {
        Intrinsics.m151744j(name, "name");
        return (List) this.values.get(name);
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: b */
    public Set mo147280b() {
        return CollectionsJvmKt.m148078a(this.values.entrySet());
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getCaseInsensitiveName() {
        return this.caseInsensitiveName;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void clear() {
        this.values.clear();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean contains(String name) {
        Intrinsics.m151744j(name, "name");
        return this.values.containsKey(name);
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: d */
    public void mo147282d(String name, Iterable values) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(values, "values");
        List listM148146i = m148146i(name);
        Iterator it = values.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            mo146978o(str);
            listM148146i.add(str);
        }
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: e */
    public void mo147283e(StringValues stringValues) {
        Intrinsics.m151744j(stringValues, "stringValues");
        stringValues.mo146953d(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.util.StringValuesBuilderImpl$appendAll$1
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m148153b(String name, List values) {
                Intrinsics.m151744j(name, "name");
                Intrinsics.m151744j(values, "values");
                this.f169239g.mo147282d(name, values);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m148153b((String) obj, (List) obj2);
                return Unit.f175455a;
            }
        });
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: f */
    public void mo147284f(String name, String value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        mo146978o(value);
        m148146i(name).add(value);
    }

    /* JADX INFO: renamed from: g */
    public void m148147g(StringValues stringValues) {
        Intrinsics.m151744j(stringValues, "stringValues");
        stringValues.mo146953d(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.util.StringValuesBuilderImpl$appendMissing$1
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m148154b(String name, List values) {
                Intrinsics.m151744j(name, "name");
                Intrinsics.m151744j(values, "values");
                this.f169240g.m148148h(name, values);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m148154b((String) obj, (List) obj2);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public void m148148h(String name, Iterable values) {
        Set setE;
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(values, "values");
        List list = (List) this.values.get(name);
        if (list == null || (setE = kotlin.collections.CollectionsKt.m151147t1(list)) == null) {
            setE = SetsKt.m151242e();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (!setE.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        mo147282d(name, arrayList);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean isEmpty() {
        return this.values.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public String m148149j(String name) {
        Intrinsics.m151744j(name, "name");
        List listMo147279a = mo147279a(name);
        if (listMo147279a != null) {
            return (String) kotlin.collections.CollectionsKt.m151152w0(listMo147279a);
        }
        return null;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    protected final Map getValues() {
        return this.values;
    }

    /* JADX INFO: renamed from: l */
    public void m148151l(String name) {
        Intrinsics.m151744j(name, "name");
        this.values.remove(name);
    }

    /* JADX INFO: renamed from: m */
    public void m148152m(String name, String value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        mo146978o(value);
        List listM148146i = m148146i(name);
        listM148146i.clear();
        listM148146i.add(value);
    }

    /* JADX INFO: renamed from: n */
    protected void mo146977n(String name) {
        Intrinsics.m151744j(name, "name");
    }

    @Override // io.ktor.util.StringValuesBuilder
    public Set names() {
        return this.values.keySet();
    }

    /* JADX INFO: renamed from: o */
    protected void mo146978o(String value) {
        Intrinsics.m151744j(value, "value");
    }
}
