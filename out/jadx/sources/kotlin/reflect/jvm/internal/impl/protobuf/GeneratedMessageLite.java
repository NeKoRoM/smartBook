package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public abstract class GeneratedMessageLite extends AbstractMessageLite implements Serializable {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C250331 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f178922a;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            f178922a = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f178922a[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class Builder<MessageType extends GeneratedMessageLite, BuilderType extends Builder> extends AbstractMessageLite.Builder<BuilderType> {

        /* JADX INFO: renamed from: b */
        private ByteString f178923b = ByteString.f178886b;

        protected Builder() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: e */
        public Builder mo154532n() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* JADX INFO: renamed from: f */
        public final ByteString m155922f() {
            return this.f178923b;
        }

        /* JADX INFO: renamed from: h */
        public abstract Builder mo154316h(GeneratedMessageLite generatedMessageLite);

        /* JADX INFO: renamed from: i */
        public final Builder m155923i(ByteString byteString) {
            this.f178923b = byteString;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType> {

        /* JADX INFO: renamed from: c */
        private FieldSet f178924c = FieldSet.m155891g();

        /* JADX INFO: renamed from: d */
        private boolean f178925d;

        protected ExtendableBuilder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public FieldSet m155925m() {
            this.f178924c.m155910q();
            this.f178925d = false;
            return this.f178924c;
        }

        /* JADX INFO: renamed from: o */
        private void m155926o() {
            if (this.f178925d) {
                return;
            }
            this.f178924c = this.f178924c.clone();
            this.f178925d = true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
        /* JADX INFO: renamed from: n */
        public ExtendableBuilder mo154532n() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* JADX INFO: renamed from: p */
        protected final void m155927p(ExtendableMessage extendableMessage) {
            m155926o();
            this.f178924c.m155911r(extendableMessage.f178926c);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements ExtendableMessageOrBuilder<MessageType> {

        /* JADX INFO: renamed from: c */
        private final FieldSet f178926c;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: loaded from: classes9.dex */
        public class ExtensionWriter {

            /* JADX INFO: renamed from: a */
            private final Iterator f178927a;

            /* JADX INFO: renamed from: b */
            private Map.Entry f178928b;

            /* JADX INFO: renamed from: c */
            private final boolean f178929c;

            private ExtensionWriter(boolean z2) {
                Iterator itM155909p = ExtendableMessage.this.f178926c.m155909p();
                this.f178927a = itM155909p;
                if (itM155909p.hasNext()) {
                    this.f178928b = (Map.Entry) itM155909p.next();
                }
                this.f178929c = z2;
            }

            /* synthetic */ ExtensionWriter(ExtendableMessage extendableMessage, boolean z2, C250331 c250331) {
                this(z2);
            }

            /* JADX INFO: renamed from: a */
            public void m155937a(int i3, CodedOutputStream codedOutputStream) {
                while (true) {
                    Map.Entry entry = this.f178928b;
                    if (entry == null || ((ExtensionDescriptor) entry.getKey()).getNumber() >= i3) {
                        return;
                    }
                    ExtensionDescriptor extensionDescriptor = (ExtensionDescriptor) this.f178928b.getKey();
                    if (this.f178929c && extensionDescriptor.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !extensionDescriptor.isRepeated()) {
                        codedOutputStream.m155862f0(extensionDescriptor.getNumber(), (MessageLite) this.f178928b.getValue());
                    } else {
                        FieldSet.m155900z(extensionDescriptor, this.f178928b.getValue(), codedOutputStream);
                    }
                    if (this.f178927a.hasNext()) {
                        this.f178928b = (Map.Entry) this.f178927a.next();
                    } else {
                        this.f178928b = null;
                    }
                }
            }
        }

        protected ExtendableMessage() {
            this.f178926c = FieldSet.m155895t();
        }

        protected ExtendableMessage(ExtendableBuilder extendableBuilder) {
            this.f178926c = extendableBuilder.m155925m();
        }

        /* JADX INFO: renamed from: w */
        private void m155929w(GeneratedExtension generatedExtension) {
            if (generatedExtension.m155941b() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        /* JADX INFO: renamed from: g */
        protected void mo155920g() {
            this.f178926c.m155910q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        /* JADX INFO: renamed from: m */
        protected boolean mo155921m(CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i3) {
            return GeneratedMessageLite.m155919n(this.f178926c, getDefaultInstanceForType(), codedInputStream, codedOutputStream, extensionRegistryLite, i3);
        }

        /* JADX INFO: renamed from: p */
        protected boolean m155930p() {
            return this.f178926c.m155908n();
        }

        /* JADX INFO: renamed from: q */
        protected int m155931q() {
            return this.f178926c.m155906k();
        }

        /* JADX INFO: renamed from: r */
        public final Object m155932r(GeneratedExtension generatedExtension) {
            m155929w(generatedExtension);
            Object objM155903h = this.f178926c.m155903h(generatedExtension.f178939d);
            return objM155903h == null ? generatedExtension.f178937b : generatedExtension.m155940a(objM155903h);
        }

        /* JADX INFO: renamed from: s */
        public final Object m155933s(GeneratedExtension generatedExtension, int i3) {
            m155929w(generatedExtension);
            return generatedExtension.m155944e(this.f178926c.m155904i(generatedExtension.f178939d, i3));
        }

        /* JADX INFO: renamed from: t */
        public final int m155934t(GeneratedExtension generatedExtension) {
            m155929w(generatedExtension);
            return this.f178926c.m155905j(generatedExtension.f178939d);
        }

        /* JADX INFO: renamed from: u */
        public final boolean m155935u(GeneratedExtension generatedExtension) {
            m155929w(generatedExtension);
            return this.f178926c.m155907m(generatedExtension.f178939d);
        }

        /* JADX INFO: renamed from: v */
        protected ExtensionWriter m155936v() {
            return new ExtensionWriter(this, false, null);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage> extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor> {

        /* JADX INFO: renamed from: b */
        final Internal.EnumLiteMap f178931b;

        /* JADX INFO: renamed from: c */
        final int f178932c;

        /* JADX INFO: renamed from: d */
        final WireFormat.FieldType f178933d;

        /* JADX INFO: renamed from: f */
        final boolean f178934f;

        /* JADX INFO: renamed from: g */
        final boolean f178935g;

        ExtensionDescriptor(Internal.EnumLiteMap enumLiteMap, int i3, WireFormat.FieldType fieldType, boolean z2, boolean z3) {
            this.f178931b = enumLiteMap;
            this.f178932c = i3;
            this.f178933d = fieldType;
            this.f178934f = z2;
            this.f178935g = z3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(ExtensionDescriptor extensionDescriptor) {
            return this.f178932c - extensionDescriptor.f178932c;
        }

        /* JADX INFO: renamed from: b */
        public Internal.EnumLiteMap m155939b() {
            return this.f178931b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.JavaType getLiteJavaType() {
            return this.f178933d.m156037a();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.FieldType getLiteType() {
            return this.f178933d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.f178932c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            return this.f178935g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.f178934f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        /* JADX INFO: renamed from: z */
        public MessageLite.Builder mo155913z(MessageLite.Builder builder, MessageLite messageLite) {
            return ((Builder) builder).mo154316h((GeneratedMessageLite) messageLite);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class GeneratedExtension<ContainingType extends MessageLite, Type> {

        /* JADX INFO: renamed from: a */
        final MessageLite f178936a;

        /* JADX INFO: renamed from: b */
        final Object f178937b;

        /* JADX INFO: renamed from: c */
        final MessageLite f178938c;

        /* JADX INFO: renamed from: d */
        final ExtensionDescriptor f178939d;

        /* JADX INFO: renamed from: e */
        final Class f178940e;

        /* JADX INFO: renamed from: f */
        final Method f178941f;

        GeneratedExtension(MessageLite messageLite, Object obj, MessageLite messageLite2, ExtensionDescriptor extensionDescriptor, Class cls) {
            if (messageLite == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (extensionDescriptor.getLiteType() == WireFormat.FieldType.f179016o && messageLite2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f178936a = messageLite;
            this.f178937b = obj;
            this.f178938c = messageLite2;
            this.f178939d = extensionDescriptor;
            this.f178940e = cls;
            if (Internal.EnumLite.class.isAssignableFrom(cls)) {
                this.f178941f = GeneratedMessageLite.m155915e(cls, "valueOf", Integer.TYPE);
            } else {
                this.f178941f = null;
            }
        }

        /* JADX INFO: renamed from: a */
        Object m155940a(Object obj) {
            if (!this.f178939d.isRepeated()) {
                return m155944e(obj);
            }
            if (this.f178939d.getLiteJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(m155944e(it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public MessageLite m155941b() {
            return this.f178936a;
        }

        /* JADX INFO: renamed from: c */
        public MessageLite m155942c() {
            return this.f178938c;
        }

        /* JADX INFO: renamed from: d */
        public int m155943d() {
            return this.f178939d.getNumber();
        }

        /* JADX INFO: renamed from: e */
        Object m155944e(Object obj) {
            return this.f178939d.getLiteJavaType() == WireFormat.JavaType.ENUM ? GeneratedMessageLite.m155916f(this.f178941f, null, (Integer) obj) : obj;
        }

        /* JADX INFO: renamed from: f */
        Object m155945f(Object obj) {
            return this.f178939d.getLiteJavaType() == WireFormat.JavaType.ENUM ? Integer.valueOf(((Internal.EnumLite) obj).getNumber()) : obj;
        }
    }

    protected GeneratedMessageLite() {
    }

    protected GeneratedMessageLite(Builder builder) {
    }

    /* JADX INFO: renamed from: e */
    static Method m155915e(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e3) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb.append("Generated message class \"");
            sb.append(name);
            sb.append("\" missing method \"");
            sb.append(strValueOf);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e3);
        }
    }

    /* JADX INFO: renamed from: f */
    static Object m155916f(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: i */
    public static GeneratedExtension m155917i(MessageLite messageLite, MessageLite messageLite2, Internal.EnumLiteMap enumLiteMap, int i3, WireFormat.FieldType fieldType, boolean z2, Class cls) {
        return new GeneratedExtension(messageLite, Collections.emptyList(), messageLite2, new ExtensionDescriptor(enumLiteMap, i3, fieldType, true, z2), cls);
    }

    /* JADX INFO: renamed from: k */
    public static GeneratedExtension m155918k(MessageLite messageLite, Object obj, MessageLite messageLite2, Internal.EnumLiteMap enumLiteMap, int i3, WireFormat.FieldType fieldType, Class cls) {
        return new GeneratedExtension(messageLite, obj, messageLite2, new ExtensionDescriptor(enumLiteMap, i3, fieldType, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    /* JADX INFO: renamed from: n */
    public static boolean m155919n(FieldSet fieldSet, MessageLite messageLite, CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i3) throws InvalidProtocolBufferException {
        boolean z2;
        boolean z3;
        Object objBuild;
        MessageLite messageLite2;
        int iM156035b = WireFormat.m156035b(i3);
        GeneratedExtension generatedExtensionM155886b = extensionRegistryLite.m155886b(messageLite, WireFormat.m156034a(i3));
        if (generatedExtensionM155886b == null) {
            z2 = true;
            z3 = false;
        } else if (iM156035b == FieldSet.m155892l(generatedExtensionM155886b.f178939d.getLiteType(), false)) {
            z2 = false;
            z3 = false;
        } else {
            ExtensionDescriptor extensionDescriptor = generatedExtensionM155886b.f178939d;
            if (extensionDescriptor.f178934f && extensionDescriptor.f178933d.mo156039c() && iM156035b == FieldSet.m155892l(generatedExtensionM155886b.f178939d.getLiteType(), true)) {
                z2 = false;
                z3 = true;
            } else {
                z2 = true;
                z3 = false;
            }
        }
        if (z2) {
            return codedInputStream.m155782P(i3, codedOutputStream);
        }
        if (z3) {
            int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
            if (generatedExtensionM155886b.f178939d.getLiteType() == WireFormat.FieldType.f179019r) {
                while (codedInputStream.m155786e() > 0) {
                    Internal.EnumLite enumLiteFindValueByNumber = generatedExtensionM155886b.f178939d.m155939b().findValueByNumber(codedInputStream.m155793n());
                    if (enumLiteFindValueByNumber == null) {
                        return true;
                    }
                    fieldSet.m155901a(generatedExtensionM155886b.f178939d, generatedExtensionM155886b.m155945f(enumLiteFindValueByNumber));
                }
            } else {
                while (codedInputStream.m155786e() > 0) {
                    fieldSet.m155901a(generatedExtensionM155886b.f178939d, FieldSet.m155896u(codedInputStream, generatedExtensionM155886b.f178939d.getLiteType(), false));
                }
            }
            codedInputStream.m155788i(iM155789j);
        } else {
            int i4 = C250331.f178922a[generatedExtensionM155886b.f178939d.getLiteJavaType().ordinal()];
            if (i4 == 1) {
                MessageLite.Builder builder = (generatedExtensionM155886b.f178939d.isRepeated() || (messageLite2 = (MessageLite) fieldSet.m155903h(generatedExtensionM155886b.f178939d)) == null) ? null : messageLite2.toBuilder();
                if (builder == null) {
                    builder = generatedExtensionM155886b.m155942c().newBuilderForType();
                }
                if (generatedExtensionM155886b.f178939d.getLiteType() == WireFormat.FieldType.f179015n) {
                    codedInputStream.m155797r(generatedExtensionM155886b.m155943d(), builder, extensionRegistryLite);
                } else {
                    codedInputStream.m155801v(builder, extensionRegistryLite);
                }
                objBuild = builder.build();
            } else if (i4 != 2) {
                objBuild = FieldSet.m155896u(codedInputStream, generatedExtensionM155886b.f178939d.getLiteType(), false);
            } else {
                int iM155793n = codedInputStream.m155793n();
                Internal.EnumLite enumLiteFindValueByNumber2 = generatedExtensionM155886b.f178939d.m155939b().findValueByNumber(iM155793n);
                if (enumLiteFindValueByNumber2 == null) {
                    codedOutputStream.m155871o0(i3);
                    codedOutputStream.m155881y0(iM155793n);
                    return true;
                }
                objBuild = enumLiteFindValueByNumber2;
            }
            if (generatedExtensionM155886b.f178939d.isRepeated()) {
                fieldSet.m155901a(generatedExtensionM155886b.f178939d, generatedExtensionM155886b.m155945f(objBuild));
            } else {
                fieldSet.m155912v(generatedExtensionM155886b.f178939d, generatedExtensionM155886b.m155945f(objBuild));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    protected void mo155920g() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
    public Parser getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    /* JADX INFO: renamed from: m */
    protected boolean mo155921m(CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i3) {
        return codedInputStream.m155782P(i3, codedOutputStream);
    }
}
