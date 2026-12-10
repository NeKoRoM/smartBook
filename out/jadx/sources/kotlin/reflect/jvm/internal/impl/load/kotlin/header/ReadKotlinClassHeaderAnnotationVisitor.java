package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.BitEncoding;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;

/* JADX INFO: loaded from: classes11.dex */
public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {

    /* JADX INFO: renamed from: j */
    private static final boolean f177975j = C13781a.f101796g.equals(System.getProperty("kotlin.ignore.old.metadata"));

    /* JADX INFO: renamed from: k */
    private static final Map f177976k;

    /* JADX INFO: renamed from: a */
    private int[] f177977a = null;

    /* JADX INFO: renamed from: b */
    private String f177978b = null;

    /* JADX INFO: renamed from: c */
    private int f177979c = 0;

    /* JADX INFO: renamed from: d */
    private String f177980d = null;

    /* JADX INFO: renamed from: e */
    private String[] f177981e = null;

    /* JADX INFO: renamed from: f */
    private String[] f177982f = null;

    /* JADX INFO: renamed from: g */
    private String[] f177983g = null;

    /* JADX INFO: renamed from: h */
    private KotlinClassHeader.Kind f177984h = null;

    /* JADX INFO: renamed from: i */
    private String[] f177985i = null;

    /* JADX INFO: loaded from: classes12.dex */
    private static abstract class CollectStringArrayAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor {

        /* JADX INFO: renamed from: a */
        private final List f177986a = new ArrayList();

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m154261f(int i3) {
            Object[] objArr = new Object[3];
            if (i3 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i3 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i3 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i3 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i3 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* JADX INFO: renamed from: a */
        public void mo154107a() {
            mo154262g((String[]) this.f177986a.toArray(new String[0]));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* JADX INFO: renamed from: b */
        public void mo154108b(Object obj) {
            if (obj instanceof String) {
                this.f177986a.add((String) obj);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154109c(ClassId classId) {
            if (classId != null) {
                return null;
            }
            m154261f(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* JADX INFO: renamed from: d */
        public void mo154110d(ClassId classId, Name name) {
            if (classId == null) {
                m154261f(0);
            }
            if (name == null) {
                m154261f(1);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        /* JADX INFO: renamed from: e */
        public void mo154111e(ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m154261f(2);
            }
        }

        /* JADX INFO: renamed from: g */
        protected abstract void mo154262g(String[] strArr);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class KotlinMetadataArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
        private KotlinMetadataArgumentVisitor() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m154263g(int i3) {
            Object[] objArr = new Object[3];
            if (i3 == 1) {
                objArr[0] = "enumClassId";
            } else if (i3 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i3 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i3 == 1 || i3 == 2) {
                objArr[2] = "visitEnum";
            } else if (i3 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m154264h() {
            return new CollectStringArrayAnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.KotlinMetadataArgumentVisitor.1
                /* JADX INFO: renamed from: f */
                private static /* synthetic */ void m154266f(int i3) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor
                /* JADX INFO: renamed from: g */
                protected void mo154262g(String[] strArr) {
                    if (strArr == null) {
                        m154266f(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177981e = strArr;
                }
            };
        }

        /* JADX INFO: renamed from: i */
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m154265i() {
            return new CollectStringArrayAnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.KotlinMetadataArgumentVisitor.2
                /* JADX INFO: renamed from: f */
                private static /* synthetic */ void m154267f(int i3) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor
                /* JADX INFO: renamed from: g */
                protected void mo154262g(String[] strArr) {
                    if (strArr == null) {
                        m154267f(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177982f = strArr;
                }
            };
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: a */
        public void mo154105a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: b */
        public void mo154098b(Name name, ClassId classId, Name name2) {
            if (classId == null) {
                m154263g(1);
            }
            if (name2 == null) {
                m154263g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154099c(Name name, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m154263g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: d */
        public void mo154100d(Name name, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m154263g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: e */
        public void mo154101e(Name name, Object obj) {
            if (name == null) {
                return;
            }
            String strM155666b = name.m155666b();
            if (CampaignEx.JSON_KEY_AD_K.equals(strM155666b)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177984h = KotlinClassHeader.Kind.m154247c(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strM155666b)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177977a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strM155666b)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177978b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strM155666b)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177979c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strM155666b) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f177980d = str2;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: f */
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo154102f(Name name) {
            String strM155666b = name != null ? name.m155666b() : null;
            if ("d1".equals(strM155666b)) {
                return m154264h();
            }
            if ("d2".equals(strM155666b)) {
                return m154265i();
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class KotlinSerializedIrArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
        private KotlinSerializedIrArgumentVisitor() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m154268g(int i3) {
            Object[] objArr = new Object[3];
            if (i3 == 1) {
                objArr[0] = "enumClassId";
            } else if (i3 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i3 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i3 == 1 || i3 == 2) {
                objArr[2] = "visitEnum";
            } else if (i3 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m154269h() {
            return new CollectStringArrayAnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.KotlinSerializedIrArgumentVisitor.1
                /* JADX INFO: renamed from: f */
                private static /* synthetic */ void m154270f(int i3) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor
                /* JADX INFO: renamed from: g */
                protected void mo154262g(String[] strArr) {
                    if (strArr == null) {
                        m154270f(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177985i = strArr;
                }
            };
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: a */
        public void mo154105a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: b */
        public void mo154098b(Name name, ClassId classId, Name name2) {
            if (classId == null) {
                m154268g(1);
            }
            if (name2 == null) {
                m154268g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154099c(Name name, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m154268g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: d */
        public void mo154100d(Name name, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m154268g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: e */
        public void mo154101e(Name name, Object obj) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: f */
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo154102f(Name name) {
            if (DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B.equals(name != null ? name.m155666b() : null)) {
                return m154269h();
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class OldDeprecatedAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
        private OldDeprecatedAnnotationArgumentVisitor() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m154271g(int i3) {
            Object[] objArr = new Object[3];
            if (i3 == 1) {
                objArr[0] = "enumClassId";
            } else if (i3 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i3 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i3 == 1 || i3 == 2) {
                objArr[2] = "visitEnum";
            } else if (i3 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m154272h() {
            return new CollectStringArrayAnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.OldDeprecatedAnnotationArgumentVisitor.1
                /* JADX INFO: renamed from: f */
                private static /* synthetic */ void m154274f(int i3) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor
                /* JADX INFO: renamed from: g */
                protected void mo154262g(String[] strArr) {
                    if (strArr == null) {
                        m154274f(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177981e = strArr;
                }
            };
        }

        /* JADX INFO: renamed from: i */
        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor m154273i() {
            return new CollectStringArrayAnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.OldDeprecatedAnnotationArgumentVisitor.2
                /* JADX INFO: renamed from: f */
                private static /* synthetic */ void m154275f(int i3) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.CollectStringArrayAnnotationVisitor
                /* JADX INFO: renamed from: g */
                protected void mo154262g(String[] strArr) {
                    if (strArr == null) {
                        m154275f(0);
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177982f = strArr;
                }
            };
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: a */
        public void mo154105a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: b */
        public void mo154098b(Name name, ClassId classId, Name name2) {
            if (classId == null) {
                m154271g(1);
            }
            if (name2 == null) {
                m154271g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154099c(Name name, ClassId classId) {
            if (classId != null) {
                return null;
            }
            m154271g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: d */
        public void mo154100d(Name name, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                m154271g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: e */
        public void mo154101e(Name name, Object obj) {
            if (name == null) {
                return;
            }
            String strM155666b = name.m155666b();
            if ("version".equals(strM155666b)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f177977a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strM155666b)) {
                ReadKotlinClassHeaderAnnotationVisitor.this.f177978b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: f */
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo154102f(Name name) {
            String strM155666b = name != null ? name.m155666b() : null;
            if ("data".equals(strM155666b) || "filePartClassNames".equals(strM155666b)) {
                return m154272h();
            }
            if ("strings".equals(strM155666b)) {
                return m154273i();
            }
            return null;
        }
    }

    static {
        HashMap map = new HashMap();
        f177976k = map;
        map.put(ClassId.m155619m(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
        map.put(ClassId.m155619m(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        map.put(ClassId.m155619m(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        map.put(ClassId.m155619m(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        map.put(ClassId.m155619m(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }

    /* JADX INFO: renamed from: d */
    private static /* synthetic */ void m154249d(int i3) {
        Object[] objArr = new Object[3];
        if (i3 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: o */
    private boolean m154258o() {
        KotlinClassHeader.Kind kind = this.f177984h;
        return kind == KotlinClassHeader.Kind.CLASS || kind == KotlinClassHeader.Kind.FILE_FACADE || kind == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
    /* JADX INFO: renamed from: a */
    public void mo152346a() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
    /* JADX INFO: renamed from: c */
    public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo152347c(ClassId classId, SourceElement sourceElement) {
        KotlinClassHeader.Kind kind;
        if (classId == null) {
            m154249d(0);
        }
        if (sourceElement == null) {
            m154249d(1);
        }
        FqName fqNameM155620b = classId.m155620b();
        if (fqNameM155620b.equals(JvmAnnotationNames.f177362a)) {
            return new KotlinMetadataArgumentVisitor();
        }
        if (fqNameM155620b.equals(JvmAnnotationNames.f177380s)) {
            return new KotlinSerializedIrArgumentVisitor();
        }
        if (f177975j || this.f177984h != null || (kind = (KotlinClassHeader.Kind) f177976k.get(classId)) == null) {
            return null;
        }
        this.f177984h = kind;
        return new OldDeprecatedAnnotationArgumentVisitor();
    }

    /* JADX INFO: renamed from: m */
    public KotlinClassHeader m154259m(JvmMetadataVersion jvmMetadataVersion) {
        if (this.f177984h == null || this.f177977a == null) {
            return null;
        }
        JvmMetadataVersion jvmMetadataVersion2 = new JvmMetadataVersion(this.f177977a, (this.f177979c & 8) != 0);
        if (!jvmMetadataVersion2.m155597h(jvmMetadataVersion)) {
            this.f177983g = this.f177981e;
            this.f177981e = null;
        } else if (m154258o() && this.f177981e == null) {
            return null;
        }
        String[] strArr = this.f177985i;
        return new KotlinClassHeader(this.f177984h, jvmMetadataVersion2, this.f177981e, this.f177983g, this.f177982f, this.f177978b, this.f177979c, this.f177980d, strArr != null ? BitEncoding.m155585e(strArr) : null);
    }

    /* JADX INFO: renamed from: n */
    public KotlinClassHeader m154260n() {
        return m154259m(JvmMetadataVersion.f178730i);
    }
}
