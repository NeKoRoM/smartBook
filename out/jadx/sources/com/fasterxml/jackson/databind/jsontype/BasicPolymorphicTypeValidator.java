package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class BasicPolymorphicTypeValidator extends PolymorphicTypeValidator.Base implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final Set f71031b;

    /* JADX INFO: renamed from: c */
    protected final TypeMatcher[] f71032c;

    /* JADX INFO: renamed from: d */
    protected final NameMatcher[] f71033d;

    /* JADX INFO: renamed from: f */
    protected final TypeMatcher[] f71034f;

    /* JADX INFO: loaded from: classes13.dex */
    public static class Builder {

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$1 */
        class C95081 extends TypeMatcher {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Class f71035a;

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.TypeMatcher
            /* JADX INFO: renamed from: a */
            public boolean mo64765a(MapperConfig mapperConfig, Class cls) {
                return this.f71035a.isAssignableFrom(cls);
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$2 */
        /* JADX INFO: loaded from: classes7.dex */
        class C95092 extends TypeMatcher {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Pattern f71036a;

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.TypeMatcher
            /* JADX INFO: renamed from: a */
            public boolean mo64765a(MapperConfig mapperConfig, Class cls) {
                return this.f71036a.matcher(cls.getName()).matches();
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$3 */
        /* JADX INFO: loaded from: classes3.dex */
        class C95103 extends TypeMatcher {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f71037a;

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.TypeMatcher
            /* JADX INFO: renamed from: a */
            public boolean mo64765a(MapperConfig mapperConfig, Class cls) {
                return cls.getName().startsWith(this.f71037a);
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$4 */
        class C95114 extends TypeMatcher {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Class f71038a;

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.TypeMatcher
            /* JADX INFO: renamed from: a */
            public boolean mo64765a(MapperConfig mapperConfig, Class cls) {
                return this.f71038a.isAssignableFrom(cls);
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$5 */
        /* JADX INFO: loaded from: classes7.dex */
        class C95125 extends NameMatcher {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Pattern f71039a;

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.NameMatcher
            /* JADX INFO: renamed from: a */
            public boolean mo64766a(MapperConfig mapperConfig, String str) {
                return this.f71039a.matcher(str).matches();
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$6 */
        /* JADX INFO: loaded from: classes3.dex */
        class C95136 extends NameMatcher {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f71040a;

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.NameMatcher
            /* JADX INFO: renamed from: a */
            public boolean mo64766a(MapperConfig mapperConfig, String str) {
                return str.startsWith(this.f71040a);
            }
        }

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$Builder$7 */
        /* JADX INFO: loaded from: classes14.dex */
        class C95147 extends TypeMatcher {
            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.TypeMatcher
            /* JADX INFO: renamed from: a */
            public boolean mo64765a(MapperConfig mapperConfig, Class cls) {
                return cls.isArray();
            }
        }
    }

    public static abstract class NameMatcher {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo64766a(MapperConfig mapperConfig, String str);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class TypeMatcher {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo64765a(MapperConfig mapperConfig, Class cls);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: a */
    public PolymorphicTypeValidator.Validity mo64762a(MapperConfig mapperConfig, JavaType javaType) {
        Class clsM63133s = javaType.m63133s();
        Set set = this.f71031b;
        if (set != null && set.contains(clsM63133s)) {
            return PolymorphicTypeValidator.Validity.DENIED;
        }
        TypeMatcher[] typeMatcherArr = this.f71032c;
        if (typeMatcherArr != null) {
            for (TypeMatcher typeMatcher : typeMatcherArr) {
                if (typeMatcher.mo64765a(mapperConfig, clsM63133s)) {
                    return PolymorphicTypeValidator.Validity.ALLOWED;
                }
            }
        }
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: b */
    public PolymorphicTypeValidator.Validity mo64763b(MapperConfig mapperConfig, JavaType javaType, String str) {
        NameMatcher[] nameMatcherArr = this.f71033d;
        if (nameMatcherArr != null) {
            for (NameMatcher nameMatcher : nameMatcherArr) {
                if (nameMatcher.mo64766a(mapperConfig, str)) {
                    return PolymorphicTypeValidator.Validity.ALLOWED;
                }
            }
        }
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    /* JADX INFO: renamed from: c */
    public PolymorphicTypeValidator.Validity mo64764c(MapperConfig mapperConfig, JavaType javaType, JavaType javaType2) {
        if (this.f71034f != null) {
            Class clsM63133s = javaType2.m63133s();
            for (TypeMatcher typeMatcher : this.f71034f) {
                if (typeMatcher.mo64765a(mapperConfig, clsM63133s)) {
                    return PolymorphicTypeValidator.Validity.ALLOWED;
                }
            }
        }
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }
}
