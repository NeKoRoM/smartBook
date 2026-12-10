package nl.siegmann.epublib.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes10.dex */
public class TOCReference extends TitledResourceReference implements Serializable {

    /* JADX INFO: renamed from: g */
    private static final Comparator f184258g = new Comparator<TOCReference>() { // from class: nl.siegmann.epublib.domain.TOCReference.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TOCReference tOCReference, TOCReference tOCReference2) {
            return String.CASE_INSENSITIVE_ORDER.compare(tOCReference.m161838d(), tOCReference2.m161838d());
        }
    };

    /* JADX INFO: renamed from: f */
    private List f184259f;

    public TOCReference(String str, Resource resource, String str2) {
        this(str, resource, str2, new ArrayList());
    }

    public TOCReference(String str, Resource resource, String str2, List list) {
        super(resource, str, str2);
        this.f184259f = list;
    }

    /* JADX INFO: renamed from: e */
    public List m161831e(int i3) {
        TOCReference tOCReference;
        if (i3 > 2 && (tOCReference = (TOCReference) CollectionsKt.m151152w0(this.f184259f)) != null && !Objects.equals(tOCReference.m161804b(), m161804b())) {
            this.f184259f.add(0, new TOCReference(m161838d(), m161803a(), m161837c()));
        }
        return this.f184259f;
    }

    /* JADX INFO: renamed from: f */
    public void m161832f(List list) {
        this.f184259f = list;
    }
}
