package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite.Builder;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite<MessageType, BuilderType> {
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected UnknownFieldSetLite unknownFields = UnknownFieldSetLite.m30084e();
    protected int memoizedSerializedSize = -1;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.GeneratedMessageLite$1 */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class C22111 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36871a;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            f36871a = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36871a[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class Builder<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite.Builder<MessageType, BuilderType> {

        /* JADX INFO: renamed from: b */
        private final GeneratedMessageLite f36872b;

        /* JADX INFO: renamed from: c */
        protected GeneratedMessageLite f36873c;

        /* JADX INFO: renamed from: d */
        protected boolean f36874d = false;

        protected Builder(GeneratedMessageLite generatedMessageLite) {
            this.f36872b = generatedMessageLite;
            this.f36873c = (GeneratedMessageLite) generatedMessageLite.m29713m(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        /* JADX INFO: renamed from: r */
        private void m29718r(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
            Protobuf.m29937a().m29941e(generatedMessageLite).mergeFrom(generatedMessageLite, generatedMessageLite2);
        }

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final GeneratedMessageLite build() {
            GeneratedMessageLite generatedMessageLiteBuildPartial = buildPartial();
            if (generatedMessageLiteBuildPartial.isInitialized()) {
                return generatedMessageLiteBuildPartial;
            }
            throw AbstractMessageLite.Builder.m29122h(generatedMessageLiteBuildPartial);
        }

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite buildPartial() {
            if (this.f36874d) {
                return this.f36873c;
            }
            this.f36873c.m29716u();
            this.f36874d = true;
            return this.f36873c;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder mo29123d() {
            Builder builderNewBuilderForType = getDefaultInstanceForType().newBuilderForType();
            builderNewBuilderForType.m29725q(buildPartial());
            return builderNewBuilderForType;
        }

        /* JADX INFO: renamed from: n */
        protected void mo29722n() {
            if (this.f36874d) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) this.f36873c.m29713m(MethodToInvoke.NEW_MUTABLE_INSTANCE);
                m29718r(generatedMessageLite, this.f36873c);
                this.f36873c = generatedMessageLite;
                this.f36874d = false;
            }
        }

        @Override // androidx.content.preferences.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite getDefaultInstanceForType() {
            return this.f36872b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder mo29124e(GeneratedMessageLite generatedMessageLite) {
            return m29725q(generatedMessageLite);
        }

        /* JADX INFO: renamed from: q */
        public Builder m29725q(GeneratedMessageLite generatedMessageLite) {
            mo29722n();
            m29718r(this.f36873c, generatedMessageLite);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: loaded from: classes11.dex */
    public static class DefaultInstanceBasedParser<T extends GeneratedMessageLite<T, ?>> extends AbstractParser<T> {

        /* JADX INFO: renamed from: b */
        private final GeneratedMessageLite f36875b;

        public DefaultInstanceBasedParser(GeneratedMessageLite generatedMessageLite) {
            this.f36875b = generatedMessageLite;
        }

        @Override // androidx.content.preferences.protobuf.Parser
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite mo29726a(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageLite.m29708z(this.f36875b, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite.Builder
        /* JADX INFO: renamed from: n */
        protected void mo29722n() {
            if (this.f36874d) {
                super.mo29722n();
                GeneratedMessageLite generatedMessageLite = this.f36873c;
                ((ExtendableMessage) generatedMessageLite).extensions = ((ExtendableMessage) generatedMessageLite).extensions.clone();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite.Builder
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public final ExtendableMessage buildPartial() {
            if (this.f36874d) {
                return (ExtendableMessage) this.f36873c;
            }
            ((ExtendableMessage) this.f36873c).extensions.m29680s();
            return (ExtendableMessage) super.buildPartial();
        }
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends GeneratedMessageLite<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected FieldSet<ExtensionDescriptor> extensions;

        /* JADX INFO: loaded from: classes4.dex */
        protected class ExtensionWriter {
        }

        /* JADX INFO: renamed from: C */
        FieldSet m29729C() {
            if (this.extensions.m29677n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite, androidx.content.preferences.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite, androidx.content.preferences.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // androidx.content.preferences.protobuf.GeneratedMessageLite, androidx.content.preferences.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return super.toBuilder();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor> {

        /* JADX INFO: renamed from: b */
        final Internal.EnumLiteMap f36876b;

        /* JADX INFO: renamed from: c */
        final int f36877c;

        /* JADX INFO: renamed from: d */
        final WireFormat.FieldType f36878d;

        /* JADX INFO: renamed from: f */
        final boolean f36879f;

        /* JADX INFO: renamed from: g */
        final boolean f36880g;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(ExtensionDescriptor extensionDescriptor) {
            return this.f36877c - extensionDescriptor.f36877c;
        }

        /* JADX INFO: renamed from: b */
        public Internal.EnumLiteMap m29731b() {
            return this.f36876b;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.JavaType getLiteJavaType() {
            return this.f36878d.m30264a();
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.FieldType getLiteType() {
            return this.f36878d;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.f36877c;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            return this.f36880g;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.f36879f;
        }

        @Override // androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite
        /* JADX INFO: renamed from: o */
        public MessageLite.Builder mo29683o(MessageLite.Builder builder, MessageLite messageLite) {
            return ((Builder) builder).m29725q((GeneratedMessageLite) messageLite);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class GeneratedExtension<ContainingType extends MessageLite, Type> extends ExtensionLite<ContainingType, Type> {

        /* JADX INFO: renamed from: a */
        final MessageLite f36881a;

        /* JADX INFO: renamed from: b */
        final ExtensionDescriptor f36882b;

        /* JADX INFO: renamed from: a */
        public WireFormat.FieldType m29732a() {
            return this.f36882b.getLiteType();
        }

        /* JADX INFO: renamed from: b */
        public MessageLite m29733b() {
            return this.f36881a;
        }

        /* JADX INFO: renamed from: c */
        public int m29734c() {
            return this.f36882b.getNumber();
        }

        /* JADX INFO: renamed from: d */
        public boolean m29735d() {
            return this.f36882b.f36879f;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: loaded from: classes7.dex */
    protected static final class SerializedForm implements Serializable {
    }

    /* JADX INFO: renamed from: A */
    protected static void m29699A(Class cls, GeneratedMessageLite generatedMessageLite) {
        defaultInstanceMap.put(cls, generatedMessageLite);
    }

    /* JADX INFO: renamed from: k */
    private static GeneratedMessageLite m29700k(GeneratedMessageLite generatedMessageLite) throws InvalidProtocolBufferException {
        if (generatedMessageLite == null || generatedMessageLite.isInitialized()) {
            return generatedMessageLite;
        }
        throw generatedMessageLite.m29117f().m30060a().m29772j(generatedMessageLite);
    }

    /* JADX INFO: renamed from: p */
    protected static Internal.ProtobufList m29701p() {
        return ProtobufArrayList.m29944e();
    }

    /* JADX INFO: renamed from: q */
    static GeneratedMessageLite m29702q(Class cls) {
        GeneratedMessageLite defaultInstanceForType = defaultInstanceMap.get(cls);
        if (defaultInstanceForType == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                defaultInstanceForType = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (defaultInstanceForType == null) {
            defaultInstanceForType = ((GeneratedMessageLite) UnsafeUtil.m30154j(cls)).getDefaultInstanceForType();
            if (defaultInstanceForType == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, defaultInstanceForType);
        }
        return defaultInstanceForType;
    }

    /* JADX INFO: renamed from: s */
    static Object m29703s(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: t */
    protected static final boolean m29704t(GeneratedMessageLite generatedMessageLite, boolean z2) {
        byte bByteValue = ((Byte) generatedMessageLite.m29713m(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = Protobuf.m29937a().m29941e(generatedMessageLite).isInitialized(generatedMessageLite);
        if (z2) {
            generatedMessageLite.m29714n(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? generatedMessageLite : null);
        }
        return zIsInitialized;
    }

    /* JADX INFO: renamed from: v */
    protected static Internal.ProtobufList m29705v(Internal.ProtobufList protobufList) {
        int size = protobufList.size();
        return protobufList.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: renamed from: x */
    protected static Object m29706x(MessageLite messageLite, String str, Object[] objArr) {
        return new RawMessageInfo(messageLite, str, objArr);
    }

    /* JADX INFO: renamed from: y */
    protected static GeneratedMessageLite m29707y(GeneratedMessageLite generatedMessageLite, InputStream inputStream) {
        return m29700k(m29708z(generatedMessageLite, CodedInputStream.m29380f(inputStream), ExtensionRegistryLite.m29622b()));
    }

    /* JADX INFO: renamed from: z */
    static GeneratedMessageLite m29708z(GeneratedMessageLite generatedMessageLite, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLite2 = (GeneratedMessageLite) generatedMessageLite.m29713m(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            Schema schemaM29941e = Protobuf.m29937a().m29941e(generatedMessageLite2);
            schemaM29941e.mo29920b(generatedMessageLite2, CodedInputStreamReader.m29476h(codedInputStream), extensionRegistryLite);
            schemaM29941e.makeImmutable(generatedMessageLite2);
            return generatedMessageLite2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage()).m29772j(generatedMessageLite2);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final Builder toBuilder() {
        Builder builder = (Builder) m29713m(MethodToInvoke.NEW_BUILDER);
        builder.m29725q(this);
        return builder;
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    /* JADX INFO: renamed from: a */
    public void mo29710a(CodedOutputStream codedOutputStream) {
        Protobuf.m29937a().m29941e(this).mo29919a(this, CodedOutputStreamWriter.m29598g(codedOutputStream));
    }

    @Override // androidx.content.preferences.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: c */
    int mo29115c() {
        return this.memoizedSerializedSize;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (getDefaultInstanceForType().getClass().isInstance(obj)) {
            return Protobuf.m29937a().m29941e(this).equals(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    public final Parser getParserForType() {
        return (Parser) m29713m(MethodToInvoke.GET_PARSER);
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = Protobuf.m29937a().m29941e(this).getSerializedSize(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // androidx.content.preferences.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: h */
    void mo29118h(int i3) {
        this.memoizedSerializedSize = i3;
    }

    public int hashCode() {
        int i3 = this.memoizedHashCode;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Protobuf.m29937a().m29941e(this).hashCode(this);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // androidx.content.preferences.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return m29704t(this, true);
    }

    /* JADX INFO: renamed from: j */
    Object m29711j() {
        return m29713m(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: renamed from: l */
    protected final Builder m29712l() {
        return (Builder) m29713m(MethodToInvoke.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: m */
    protected Object m29713m(MethodToInvoke methodToInvoke) {
        return mo29034o(methodToInvoke, null, null);
    }

    /* JADX INFO: renamed from: n */
    protected Object m29714n(MethodToInvoke methodToInvoke, Object obj) {
        return mo29034o(methodToInvoke, obj, null);
    }

    /* JADX INFO: renamed from: o */
    protected abstract Object mo29034o(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    @Override // androidx.content.preferences.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final GeneratedMessageLite getDefaultInstanceForType() {
        return (GeneratedMessageLite) m29713m(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public String toString() {
        return MessageLiteToString.m29859e(this, super.toString());
    }

    /* JADX INFO: renamed from: u */
    protected void m29716u() {
        Protobuf.m29937a().m29941e(this).makeImmutable(this);
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final Builder newBuilderForType() {
        return (Builder) m29713m(MethodToInvoke.NEW_BUILDER);
    }
}
