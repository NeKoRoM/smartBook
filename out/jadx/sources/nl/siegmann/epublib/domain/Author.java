package nl.siegmann.epublib.domain;

import java.io.Serializable;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes3.dex */
public class Author implements Serializable {

    /* JADX INFO: renamed from: b */
    private String f183961b;

    /* JADX INFO: renamed from: c */
    private String f183962c;

    /* JADX INFO: renamed from: d */
    private Relator f183963d;

    public Author(String str) {
        this("", str);
    }

    public Author(String str, String str2) {
        this.f183963d = Relator.AUTHOR;
        this.f183961b = str;
        this.f183962c = str2;
    }

    /* JADX INFO: renamed from: a */
    public Relator m161738a(String str) {
        Relator relatorM161791b = Relator.m161791b(str);
        if (relatorM161791b == null) {
            relatorM161791b = Relator.AUTHOR;
        }
        this.f183963d = relatorM161791b;
        return relatorM161791b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Author)) {
            return false;
        }
        Author author = (Author) obj;
        return StringUtil.m161900e(this.f183961b, author.f183961b) && StringUtil.m161900e(this.f183962c, author.f183962c);
    }

    public int hashCode() {
        return StringUtil.m161901f(this.f183961b, this.f183962c);
    }

    public String toString() {
        return this.f183961b + " " + this.f183962c;
    }
}
