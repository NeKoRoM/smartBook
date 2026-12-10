package androidx.core.app;

import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.IconCompat;
import com.json.C14170v8;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class Person {

    /* JADX INFO: renamed from: a */
    CharSequence f35343a;

    /* JADX INFO: renamed from: b */
    IconCompat f35344b;

    /* JADX INFO: renamed from: c */
    String f35345c;

    /* JADX INFO: renamed from: d */
    String f35346d;

    /* JADX INFO: renamed from: e */
    boolean f35347e;

    /* JADX INFO: renamed from: f */
    boolean f35348f;

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api22Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Person m26817a(PersistableBundle persistableBundle) {
            return new Builder().m26826f(persistableBundle.getString("name")).m26827g(persistableBundle.getString("uri")).m26825e(persistableBundle.getString(C14170v8.h.f104159W)).m26822b(persistableBundle.getBoolean("isBot")).m26824d(persistableBundle.getBoolean("isImportant")).m26821a();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static PersistableBundle m26818b(Person person) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = person.f35343a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", person.f35345c);
            persistableBundle.putString(C14170v8.h.f104159W, person.f35346d);
            persistableBundle.putBoolean("isBot", person.f35347e);
            persistableBundle.putBoolean("isImportant", person.f35348f);
            return persistableBundle;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Person m26819a(android.app.Person person) {
            return new Builder().m26826f(person.getName()).m26823c(person.getIcon() != null ? IconCompat.m27214c(person.getIcon()) : null).m26827g(person.getUri()).m26825e(person.getKey()).m26822b(person.isBot()).m26824d(person.isImportant()).m26821a();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static android.app.Person m26820b(Person person) {
            return new android.app.Person.Builder().setName(person.m26810d()).setIcon(person.m26808b() != null ? person.m26808b().m27237y() : null).setUri(person.m26811e()).setKey(person.m26809c()).setBot(person.m26812f()).setImportant(person.m26813g()).build();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        CharSequence f35349a;

        /* JADX INFO: renamed from: b */
        IconCompat f35350b;

        /* JADX INFO: renamed from: c */
        String f35351c;

        /* JADX INFO: renamed from: d */
        String f35352d;

        /* JADX INFO: renamed from: e */
        boolean f35353e;

        /* JADX INFO: renamed from: f */
        boolean f35354f;

        /* JADX INFO: renamed from: a */
        public Person m26821a() {
            return new Person(this);
        }

        /* JADX INFO: renamed from: b */
        public Builder m26822b(boolean z2) {
            this.f35353e = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m26823c(IconCompat iconCompat) {
            this.f35350b = iconCompat;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m26824d(boolean z2) {
            this.f35354f = z2;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m26825e(String str) {
            this.f35352d = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m26826f(CharSequence charSequence) {
            this.f35349a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m26827g(String str) {
            this.f35351c = str;
            return this;
        }
    }

    Person(Builder builder) {
        this.f35343a = builder.f35349a;
        this.f35344b = builder.f35350b;
        this.f35345c = builder.f35351c;
        this.f35346d = builder.f35352d;
        this.f35347e = builder.f35353e;
        this.f35348f = builder.f35354f;
    }

    /* JADX INFO: renamed from: a */
    public static Person m26807a(android.app.Person person) {
        return Api28Impl.m26819a(person);
    }

    /* JADX INFO: renamed from: b */
    public IconCompat m26808b() {
        return this.f35344b;
    }

    /* JADX INFO: renamed from: c */
    public String m26809c() {
        return this.f35346d;
    }

    /* JADX INFO: renamed from: d */
    public CharSequence m26810d() {
        return this.f35343a;
    }

    /* JADX INFO: renamed from: e */
    public String m26811e() {
        return this.f35345c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Person)) {
            return false;
        }
        Person person = (Person) obj;
        String strM26809c = m26809c();
        String strM26809c2 = person.m26809c();
        if (strM26809c == null && strM26809c2 == null) {
            return Objects.equals(Objects.toString(m26810d()), Objects.toString(person.m26810d())) && Objects.equals(m26811e(), person.m26811e()) && Boolean.valueOf(m26812f()).equals(Boolean.valueOf(person.m26812f())) && Boolean.valueOf(m26813g()).equals(Boolean.valueOf(person.m26813g()));
        }
        return Objects.equals(strM26809c, strM26809c2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m26812f() {
        return this.f35347e;
    }

    /* JADX INFO: renamed from: g */
    public boolean m26813g() {
        return this.f35348f;
    }

    /* JADX INFO: renamed from: h */
    public String m26814h() {
        String str = this.f35345c;
        if (str != null) {
            return str;
        }
        if (this.f35343a == null) {
            return "";
        }
        return "name:" + ((Object) this.f35343a);
    }

    public int hashCode() {
        String strM26809c = m26809c();
        return strM26809c != null ? strM26809c.hashCode() : Objects.hash(m26810d(), m26811e(), Boolean.valueOf(m26812f()), Boolean.valueOf(m26813g()));
    }

    /* JADX INFO: renamed from: i */
    public android.app.Person m26815i() {
        return Api28Impl.m26820b(this);
    }

    /* JADX INFO: renamed from: j */
    public Bundle m26816j() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f35343a);
        IconCompat iconCompat = this.f35344b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m27236x() : null);
        bundle.putString("uri", this.f35345c);
        bundle.putString(C14170v8.h.f104159W, this.f35346d);
        bundle.putBoolean("isBot", this.f35347e);
        bundle.putBoolean("isImportant", this.f35348f);
        return bundle;
    }
}
