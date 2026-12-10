package p368f0;

import com.kursx.fb2.Tag;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: f0.a */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC23040a {
    /* JADX INFO: renamed from: a */
    public static String m143828a(List list, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(((Tag) it.next()).mo99277a());
            sb.append(str);
        }
        return sb.length() <= str.length() ? "" : sb.substring(0, sb.length() - str.length()).trim();
    }

    /* JADX INFO: renamed from: b */
    public static String m143829b(List list, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(((Tag) it.next()).mo99277a());
            sb.append(str);
        }
        return sb.length() <= str.length() ? "" : sb.substring(0, sb.length() - str.length()).trim();
    }
}
