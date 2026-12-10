package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes7.dex */
class ActivityChooserModel extends DataSetObservable {

    /* JADX INFO: renamed from: n */
    static final String f3008n = "ActivityChooserModel";

    /* JADX INFO: renamed from: o */
    private static final Object f3009o = new Object();

    /* JADX INFO: renamed from: p */
    private static final Map f3010p = new HashMap();

    /* JADX INFO: renamed from: d */
    final Context f3014d;

    /* JADX INFO: renamed from: e */
    final String f3015e;

    /* JADX INFO: renamed from: f */
    private Intent f3016f;

    /* JADX INFO: renamed from: m */
    private OnChooseActivityListener f3023m;

    /* JADX INFO: renamed from: a */
    private final Object f3011a = new Object();

    /* JADX INFO: renamed from: b */
    private final List f3012b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final List f3013c = new ArrayList();

    /* JADX INFO: renamed from: g */
    private ActivitySorter f3017g = new DefaultSorter();

    /* JADX INFO: renamed from: h */
    private int f3018h = 50;

    /* JADX INFO: renamed from: i */
    boolean f3019i = true;

    /* JADX INFO: renamed from: j */
    private boolean f3020j = false;

    /* JADX INFO: renamed from: k */
    private boolean f3021k = true;

    /* JADX INFO: renamed from: l */
    private boolean f3022l = false;

    /* JADX INFO: loaded from: classes9.dex */
    public interface ActivityChooserModelClient {
    }

    public static final class ActivityResolveInfo implements Comparable<ActivityResolveInfo> {

        /* JADX INFO: renamed from: b */
        public final ResolveInfo f3024b;

        /* JADX INFO: renamed from: c */
        public float f3025c;

        public ActivityResolveInfo(ResolveInfo resolveInfo) {
            this.f3024b = resolveInfo;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(ActivityResolveInfo activityResolveInfo) {
            return Float.floatToIntBits(activityResolveInfo.f3025c) - Float.floatToIntBits(this.f3025c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && ActivityResolveInfo.class == obj.getClass() && Float.floatToIntBits(this.f3025c) == Float.floatToIntBits(((ActivityResolveInfo) obj).f3025c);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f3025c) + 31;
        }

        public String toString() {
            return C14170v8.i.f104246d + "resolveInfo:" + this.f3024b.toString() + "; weight:" + new BigDecimal(this.f3025c) + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface ActivitySorter {
        /* JADX INFO: renamed from: a */
        void mo1306a(Intent intent, List list, List list2);
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class DefaultSorter implements ActivitySorter {

        /* JADX INFO: renamed from: a */
        private final Map f3026a = new HashMap();

        DefaultSorter() {
        }

        @Override // androidx.appcompat.widget.ActivityChooserModel.ActivitySorter
        /* JADX INFO: renamed from: a */
        public void mo1306a(Intent intent, List list, List list2) {
            Map map = this.f3026a;
            map.clear();
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ActivityResolveInfo activityResolveInfo = (ActivityResolveInfo) list.get(i3);
                activityResolveInfo.f3025c = 0.0f;
                ActivityInfo activityInfo = activityResolveInfo.f3024b.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), activityResolveInfo);
            }
            float f3 = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                HistoricalRecord historicalRecord = (HistoricalRecord) list2.get(size2);
                ActivityResolveInfo activityResolveInfo2 = (ActivityResolveInfo) map.get(historicalRecord.f3027a);
                if (activityResolveInfo2 != null) {
                    activityResolveInfo2.f3025c += historicalRecord.f3029c * f3;
                    f3 *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class HistoricalRecord {

        /* JADX INFO: renamed from: a */
        public final ComponentName f3027a;

        /* JADX INFO: renamed from: b */
        public final long f3028b;

        /* JADX INFO: renamed from: c */
        public final float f3029c;

        public HistoricalRecord(ComponentName componentName, long j3, float f3) {
            this.f3027a = componentName;
            this.f3028b = j3;
            this.f3029c = f3;
        }

        public HistoricalRecord(String str, long j3, float f3) {
            this(ComponentName.unflattenFromString(str), j3, f3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || HistoricalRecord.class != obj.getClass()) {
                return false;
            }
            HistoricalRecord historicalRecord = (HistoricalRecord) obj;
            ComponentName componentName = this.f3027a;
            if (componentName == null) {
                if (historicalRecord.f3027a != null) {
                    return false;
                }
            } else if (!componentName.equals(historicalRecord.f3027a)) {
                return false;
            }
            return this.f3028b == historicalRecord.f3028b && Float.floatToIntBits(this.f3029c) == Float.floatToIntBits(historicalRecord.f3029c);
        }

        public int hashCode() {
            ComponentName componentName = this.f3027a;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j3 = this.f3028b;
            return ((((iHashCode + 31) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Float.floatToIntBits(this.f3029c);
        }

        public String toString() {
            return C14170v8.i.f104246d + "; activity:" + this.f3027a + "; time:" + this.f3028b + "; weight:" + new BigDecimal(this.f3029c) + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface OnChooseActivityListener {
        /* JADX INFO: renamed from: a */
        boolean mo1307a(ActivityChooserModel activityChooserModel, Intent intent);
    }

    /* JADX INFO: loaded from: classes10.dex */
    private final class PersistHistoryAsyncTask extends AsyncTask<Object, Void, Void> {
        PersistHistoryAsyncTask() {
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0076 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Object... objArr) {
            List list = (List) objArr[0];
            String str = (String) objArr[1];
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = ActivityChooserModel.this.f3014d.openFileOutput(str, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument(C16907C.UTF8_NAME, Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, "historical-records");
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        HistoricalRecord historicalRecord = (HistoricalRecord) list.remove(0);
                        xmlSerializerNewSerializer.startTag(null, "historical-record");
                        xmlSerializerNewSerializer.attribute(null, "activity", historicalRecord.f3027a.flattenToString());
                        xmlSerializerNewSerializer.attribute(null, "time", String.valueOf(historicalRecord.f3028b));
                        xmlSerializerNewSerializer.attribute(null, "weight", String.valueOf(historicalRecord.f3029c));
                        xmlSerializerNewSerializer.endTag(null, "historical-record");
                    }
                    xmlSerializerNewSerializer.endTag(null, "historical-records");
                    xmlSerializerNewSerializer.endDocument();
                } catch (IOException e3) {
                    Log.e(ActivityChooserModel.f3008n, "Error writing historical record file: " + ActivityChooserModel.this.f3015e, e3);
                } catch (IllegalStateException e4) {
                    Log.e(ActivityChooserModel.f3008n, "Error writing historical record file: " + ActivityChooserModel.this.f3015e, e4);
                } catch (IllegalArgumentException e5) {
                    Log.e(ActivityChooserModel.f3008n, "Error writing historical record file: " + ActivityChooserModel.this.f3015e, e5);
                } finally {
                    ActivityChooserModel.this.f3019i = true;
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                }
                return null;
            } catch (FileNotFoundException e6) {
                Log.e(ActivityChooserModel.f3008n, "Error writing historical record file: " + str, e6);
                return null;
            }
        }
    }

    private ActivityChooserModel(Context context, String str) {
        this.f3014d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.f3015e = str;
            return;
        }
        this.f3015e = str + ".xml";
    }

    /* JADX INFO: renamed from: a */
    private boolean m1289a(HistoricalRecord historicalRecord) {
        boolean zAdd = this.f3013c.add(historicalRecord);
        if (zAdd) {
            this.f3021k = true;
            m1294l();
            m1293k();
            m1297p();
            notifyChanged();
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: c */
    private void m1290c() {
        boolean zM1292j = m1292j() | m1295m();
        m1294l();
        if (zM1292j) {
            m1297p();
            notifyChanged();
        }
    }

    /* JADX INFO: renamed from: d */
    public static ActivityChooserModel m1291d(Context context, String str) {
        ActivityChooserModel activityChooserModel;
        synchronized (f3009o) {
            try {
                Map map = f3010p;
                activityChooserModel = (ActivityChooserModel) map.get(str);
                if (activityChooserModel == null) {
                    activityChooserModel = new ActivityChooserModel(context, str);
                    map.put(str, activityChooserModel);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return activityChooserModel;
    }

    /* JADX INFO: renamed from: j */
    private boolean m1292j() {
        if (!this.f3022l || this.f3016f == null) {
            return false;
        }
        this.f3022l = false;
        this.f3012b.clear();
        List<ResolveInfo> listQueryIntentActivities = this.f3014d.getPackageManager().queryIntentActivities(this.f3016f, 0);
        int size = listQueryIntentActivities.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3012b.add(new ActivityResolveInfo(listQueryIntentActivities.get(i3)));
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    private void m1293k() {
        if (!this.f3020j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.f3021k) {
            this.f3021k = false;
            if (TextUtils.isEmpty(this.f3015e)) {
                return;
            }
            new PersistHistoryAsyncTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f3013c), this.f3015e);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m1294l() {
        int size = this.f3013c.size() - this.f3018h;
        if (size <= 0) {
            return;
        }
        this.f3021k = true;
        for (int i3 = 0; i3 < size; i3++) {
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m1295m() {
        if (!this.f3019i || !this.f3021k || TextUtils.isEmpty(this.f3015e)) {
            return false;
        }
        this.f3019i = false;
        this.f3020j = true;
        m1296n();
        return true;
    }

    /* JADX INFO: renamed from: n */
    private void m1296n() {
        FileInputStream fileInputStreamOpenFileInput;
        try {
            try {
                fileInputStreamOpenFileInput = this.f3014d.openFileInput(this.f3015e);
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, C16907C.UTF8_NAME);
                    for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                    }
                    if (!"historical-records".equals(xmlPullParserNewPullParser.getName())) {
                        throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                    }
                    List list = this.f3013c;
                    list.clear();
                    while (true) {
                        int next2 = xmlPullParserNewPullParser.next();
                        if (next2 == 1) {
                            if (fileInputStreamOpenFileInput != null) {
                                break;
                            } else {
                                return;
                            }
                        } else if (next2 != 3 && next2 != 4) {
                            if (!"historical-record".equals(xmlPullParserNewPullParser.getName())) {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                            list.add(new HistoricalRecord(xmlPullParserNewPullParser.getAttributeValue(null, "activity"), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, "time")), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                        }
                    }
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException e3) {
                    Log.e(f3008n, "Error reading historical recrod file: " + this.f3015e, e3);
                    if (fileInputStreamOpenFileInput == null) {
                    }
                } catch (XmlPullParserException e4) {
                    Log.e(f3008n, "Error reading historical recrod file: " + this.f3015e, e4);
                    if (fileInputStreamOpenFileInput == null) {
                    }
                }
            } catch (FileNotFoundException unused2) {
            }
        } catch (Throwable th) {
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m1297p() {
        if (this.f3017g == null || this.f3016f == null || this.f3012b.isEmpty() || this.f3013c.isEmpty()) {
            return false;
        }
        this.f3017g.mo1306a(this.f3016f, this.f3012b, Collections.unmodifiableList(this.f3013c));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public Intent m1298b(int i3) {
        synchronized (this.f3011a) {
            try {
                if (this.f3016f == null) {
                    return null;
                }
                m1290c();
                ActivityInfo activityInfo = ((ActivityResolveInfo) this.f3012b.get(i3)).f3024b.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f3016f);
                intent.setComponent(componentName);
                if (this.f3023m != null) {
                    if (this.f3023m.mo1307a(this, new Intent(intent))) {
                        return null;
                    }
                }
                m1289a(new HistoricalRecord(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public ResolveInfo m1299e(int i3) {
        ResolveInfo resolveInfo;
        synchronized (this.f3011a) {
            m1290c();
            resolveInfo = ((ActivityResolveInfo) this.f3012b.get(i3)).f3024b;
        }
        return resolveInfo;
    }

    /* JADX INFO: renamed from: f */
    public int m1300f() {
        int size;
        synchronized (this.f3011a) {
            m1290c();
            size = this.f3012b.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: g */
    public int m1301g(ResolveInfo resolveInfo) {
        synchronized (this.f3011a) {
            try {
                m1290c();
                List list = this.f3012b;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (((ActivityResolveInfo) list.get(i3)).f3024b == resolveInfo) {
                        return i3;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public ResolveInfo m1302h() {
        synchronized (this.f3011a) {
            try {
                m1290c();
                if (this.f3012b.isEmpty()) {
                    return null;
                }
                return ((ActivityResolveInfo) this.f3012b.get(0)).f3024b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public int m1303i() {
        int size;
        synchronized (this.f3011a) {
            m1290c();
            size = this.f3013c.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: o */
    public void m1304o(int i3) {
        synchronized (this.f3011a) {
            try {
                m1290c();
                ActivityResolveInfo activityResolveInfo = (ActivityResolveInfo) this.f3012b.get(i3);
                ActivityResolveInfo activityResolveInfo2 = (ActivityResolveInfo) this.f3012b.get(0);
                float f3 = activityResolveInfo2 != null ? (activityResolveInfo2.f3025c - activityResolveInfo.f3025c) + 5.0f : 1.0f;
                ActivityInfo activityInfo = activityResolveInfo.f3024b.activityInfo;
                m1289a(new HistoricalRecord(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f3));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
