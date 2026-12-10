package nl.siegmann.epublib.browsersupport;

import java.util.EventObject;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes12.dex */
public class NavigationEvent extends EventObject {

    /* JADX INFO: renamed from: b */
    private Resource f183950b;

    /* JADX INFO: renamed from: c */
    private int f183951c;

    /* JADX INFO: renamed from: d */
    private Navigator f183952d;

    /* JADX INFO: renamed from: f */
    private EpubBook f183953f;

    /* JADX INFO: renamed from: g */
    private int f183954g;

    /* JADX INFO: renamed from: h */
    private String f183955h;

    /* JADX INFO: renamed from: a */
    public EpubBook m161727a() {
        return m161732f().m161733a();
    }

    /* JADX INFO: renamed from: b */
    public String m161728b() {
        return this.f183952d.m161734b();
    }

    /* JADX INFO: renamed from: c */
    public Resource m161729c() {
        return this.f183952d.m161735c();
    }

    /* JADX INFO: renamed from: d */
    public int m161730d() {
        return this.f183952d.m161736d();
    }

    /* JADX INFO: renamed from: e */
    public int m161731e() {
        return this.f183952d.m161737e();
    }

    /* JADX INFO: renamed from: f */
    public Navigator m161732f() {
        return this.f183952d;
    }

    @Override // java.util.EventObject
    public String toString() {
        return StringUtil.m161909n("oldSectionPos", Integer.valueOf(this.f183954g), "oldResource", this.f183950b, "oldBook", this.f183953f, "oldFragmentId", this.f183955h, "oldSpinePos", Integer.valueOf(this.f183951c), "currentPagePos", Integer.valueOf(m161730d()), "currentResource", m161729c(), "currentBook", m161727a(), "currentFragmentId", m161728b(), "currentSpinePos", Integer.valueOf(m161731e()));
    }
}
