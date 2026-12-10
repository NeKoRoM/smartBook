package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import com.json.InterfaceC13347c3;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* JADX INFO: loaded from: classes5.dex */
public final class JvmProtoBuf {

    /* JADX INFO: renamed from: a */
    public static final GeneratedMessageLite.GeneratedExtension f178626a;

    /* JADX INFO: renamed from: b */
    public static final GeneratedMessageLite.GeneratedExtension f178627b;

    /* JADX INFO: renamed from: c */
    public static final GeneratedMessageLite.GeneratedExtension f178628c;

    /* JADX INFO: renamed from: d */
    public static final GeneratedMessageLite.GeneratedExtension f178629d;

    /* JADX INFO: renamed from: e */
    public static final GeneratedMessageLite.GeneratedExtension f178630e;

    /* JADX INFO: renamed from: f */
    public static final GeneratedMessageLite.GeneratedExtension f178631f;

    /* JADX INFO: renamed from: g */
    public static final GeneratedMessageLite.GeneratedExtension f178632g;

    /* JADX INFO: renamed from: h */
    public static final GeneratedMessageLite.GeneratedExtension f178633h;

    /* JADX INFO: renamed from: i */
    public static final GeneratedMessageLite.GeneratedExtension f178634i;

    /* JADX INFO: renamed from: j */
    public static final GeneratedMessageLite.GeneratedExtension f178635j;

    /* JADX INFO: renamed from: k */
    public static final GeneratedMessageLite.GeneratedExtension f178636k;

    /* JADX INFO: renamed from: l */
    public static final GeneratedMessageLite.GeneratedExtension f178637l;

    /* JADX INFO: renamed from: m */
    public static final GeneratedMessageLite.GeneratedExtension f178638m;

    /* JADX INFO: renamed from: n */
    public static final GeneratedMessageLite.GeneratedExtension f178639n;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class JvmFieldSignature extends GeneratedMessageLite implements JvmFieldSignatureOrBuilder {

        /* JADX INFO: renamed from: j */
        private static final JvmFieldSignature f178640j;

        /* JADX INFO: renamed from: k */
        public static Parser f178641k = new AbstractParser<JvmFieldSignature>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JvmFieldSignature(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178642c;

        /* JADX INFO: renamed from: d */
        private int f178643d;

        /* JADX INFO: renamed from: f */
        private int f178644f;

        /* JADX INFO: renamed from: g */
        private int f178645g;

        /* JADX INFO: renamed from: h */
        private byte f178646h;

        /* JADX INFO: renamed from: i */
        private int f178647i;

        /* JADX INFO: loaded from: classes7.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<JvmFieldSignature, Builder> implements JvmFieldSignatureOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178648c;

            /* JADX INFO: renamed from: d */
            private int f178649d;

            /* JADX INFO: renamed from: f */
            private int f178650f;

            private Builder() {
                m155440q();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155439p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155440q() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature build() {
                JvmFieldSignature jvmFieldSignatureM155442n = m155442n();
                if (jvmFieldSignatureM155442n.isInitialized()) {
                    return jvmFieldSignatureM155442n;
                }
                throw AbstractMessageLite.Builder.m155717d(jvmFieldSignatureM155442n);
            }

            /* JADX INFO: renamed from: n */
            public JvmFieldSignature m155442n() {
                JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(this);
                int i3 = this.f178648c;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                jvmFieldSignature.f178644f = this.f178649d;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                jvmFieldSignature.f178645g = this.f178650f;
                jvmFieldSignature.f178643d = i4;
                return jvmFieldSignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155439p().mo154316h(m155442n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(JvmFieldSignature jvmFieldSignature) {
                if (jvmFieldSignature == JvmFieldSignature.m155427s()) {
                    return this;
                }
                if (jvmFieldSignature.m155436w()) {
                    m155447u(jvmFieldSignature.m155434u());
                }
                if (jvmFieldSignature.m155435v()) {
                    m155446t(jvmFieldSignature.m155433t());
                }
                m155923i(m155922f().m155741b(jvmFieldSignature.f178642c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                JvmFieldSignature jvmFieldSignature = null;
                try {
                    try {
                        JvmFieldSignature jvmFieldSignature2 = (JvmFieldSignature) JvmFieldSignature.f178641k.mo154293d(codedInputStream, extensionRegistryLite);
                        if (jvmFieldSignature2 != null) {
                            mo154316h(jvmFieldSignature2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        JvmFieldSignature jvmFieldSignature3 = (JvmFieldSignature) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            jvmFieldSignature = jvmFieldSignature3;
                            if (jvmFieldSignature != null) {
                                mo154316h(jvmFieldSignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (jvmFieldSignature != null) {
                        mo154316h(jvmFieldSignature);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: t */
            public Builder m155446t(int i3) {
                this.f178648c |= 2;
                this.f178650f = i3;
                return this;
            }

            /* JADX INFO: renamed from: u */
            public Builder m155447u(int i3) {
                this.f178648c |= 1;
                this.f178649d = i3;
                return this;
            }
        }

        static {
            JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(true);
            f178640j = jvmFieldSignature;
            jvmFieldSignature.m155428x();
        }

        private JvmFieldSignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178646h = (byte) -1;
            this.f178647i = -1;
            m155428x();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 8) {
                                this.f178643d |= 1;
                                this.f178644f = codedInputStream.m155798s();
                            } else if (iM155779K == 16) {
                                this.f178643d |= 2;
                                this.f178645g = codedInputStream.m155798s();
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178642c = outputM155739p.m155758e();
                        }
                        mo155920g();
                        throw th;
                    }
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.m155958j(this);
                } catch (IOException e4) {
                    throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                }
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178642c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private JvmFieldSignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178646h = (byte) -1;
            this.f178647i = -1;
            this.f178642c = builder.m155922f();
        }

        private JvmFieldSignature(boolean z2) {
            this.f178646h = (byte) -1;
            this.f178647i = -1;
            this.f178642c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: s */
        public static JvmFieldSignature m155427s() {
            return f178640j;
        }

        /* JADX INFO: renamed from: x */
        private void m155428x() {
            this.f178644f = 0;
            this.f178645g = 0;
        }

        /* JADX INFO: renamed from: y */
        public static Builder m155429y() {
            return Builder.m155439p();
        }

        /* JADX INFO: renamed from: z */
        public static Builder m155430z(JvmFieldSignature jvmFieldSignature) {
            return m155429y().mo154316h(jvmFieldSignature);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155429y();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155430z(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f178643d & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178644f);
            }
            if ((this.f178643d & 2) == 2) {
                codedOutputStream.m155857a0(2, this.f178645g);
            }
            codedOutputStream.m155865i0(this.f178642c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178641k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178647i;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178643d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178644f) : 0;
            if ((this.f178643d & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178645g);
            }
            int size = iM155829o + this.f178642c.size();
            this.f178647i = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178646h;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            this.f178646h = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: t */
        public int m155433t() {
            return this.f178645g;
        }

        /* JADX INFO: renamed from: u */
        public int m155434u() {
            return this.f178644f;
        }

        /* JADX INFO: renamed from: v */
        public boolean m155435v() {
            return (this.f178643d & 2) == 2;
        }

        /* JADX INFO: renamed from: w */
        public boolean m155436w() {
            return (this.f178643d & 1) == 1;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface JvmFieldSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class JvmMethodSignature extends GeneratedMessageLite implements JvmMethodSignatureOrBuilder {

        /* JADX INFO: renamed from: j */
        private static final JvmMethodSignature f178651j;

        /* JADX INFO: renamed from: k */
        public static Parser f178652k = new AbstractParser<JvmMethodSignature>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JvmMethodSignature(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178653c;

        /* JADX INFO: renamed from: d */
        private int f178654d;

        /* JADX INFO: renamed from: f */
        private int f178655f;

        /* JADX INFO: renamed from: g */
        private int f178656g;

        /* JADX INFO: renamed from: h */
        private byte f178657h;

        /* JADX INFO: renamed from: i */
        private int f178658i;

        /* JADX INFO: loaded from: classes4.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<JvmMethodSignature, Builder> implements JvmMethodSignatureOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178659c;

            /* JADX INFO: renamed from: d */
            private int f178660d;

            /* JADX INFO: renamed from: f */
            private int f178661f;

            private Builder() {
                m155465q();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155464p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155465q() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature build() {
                JvmMethodSignature jvmMethodSignatureM155467n = m155467n();
                if (jvmMethodSignatureM155467n.isInitialized()) {
                    return jvmMethodSignatureM155467n;
                }
                throw AbstractMessageLite.Builder.m155717d(jvmMethodSignatureM155467n);
            }

            /* JADX INFO: renamed from: n */
            public JvmMethodSignature m155467n() {
                JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(this);
                int i3 = this.f178659c;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                jvmMethodSignature.f178655f = this.f178660d;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                jvmMethodSignature.f178656g = this.f178661f;
                jvmMethodSignature.f178654d = i4;
                return jvmMethodSignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155464p().mo154316h(m155467n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(JvmMethodSignature jvmMethodSignature) {
                if (jvmMethodSignature == JvmMethodSignature.m155452s()) {
                    return this;
                }
                if (jvmMethodSignature.m155461w()) {
                    m155472u(jvmMethodSignature.m155459u());
                }
                if (jvmMethodSignature.m155460v()) {
                    m155471t(jvmMethodSignature.m155458t());
                }
                m155923i(m155922f().m155741b(jvmMethodSignature.f178653c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                JvmMethodSignature jvmMethodSignature = null;
                try {
                    try {
                        JvmMethodSignature jvmMethodSignature2 = (JvmMethodSignature) JvmMethodSignature.f178652k.mo154293d(codedInputStream, extensionRegistryLite);
                        if (jvmMethodSignature2 != null) {
                            mo154316h(jvmMethodSignature2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        JvmMethodSignature jvmMethodSignature3 = (JvmMethodSignature) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            jvmMethodSignature = jvmMethodSignature3;
                            if (jvmMethodSignature != null) {
                                mo154316h(jvmMethodSignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (jvmMethodSignature != null) {
                        mo154316h(jvmMethodSignature);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: t */
            public Builder m155471t(int i3) {
                this.f178659c |= 2;
                this.f178661f = i3;
                return this;
            }

            /* JADX INFO: renamed from: u */
            public Builder m155472u(int i3) {
                this.f178659c |= 1;
                this.f178660d = i3;
                return this;
            }
        }

        static {
            JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(true);
            f178651j = jvmMethodSignature;
            jvmMethodSignature.m155453x();
        }

        private JvmMethodSignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178657h = (byte) -1;
            this.f178658i = -1;
            m155453x();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 8) {
                                this.f178654d |= 1;
                                this.f178655f = codedInputStream.m155798s();
                            } else if (iM155779K == 16) {
                                this.f178654d |= 2;
                                this.f178656g = codedInputStream.m155798s();
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178653c = outputM155739p.m155758e();
                        }
                        mo155920g();
                        throw th;
                    }
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.m155958j(this);
                } catch (IOException e4) {
                    throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                }
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178653c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private JvmMethodSignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178657h = (byte) -1;
            this.f178658i = -1;
            this.f178653c = builder.m155922f();
        }

        private JvmMethodSignature(boolean z2) {
            this.f178657h = (byte) -1;
            this.f178658i = -1;
            this.f178653c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: s */
        public static JvmMethodSignature m155452s() {
            return f178651j;
        }

        /* JADX INFO: renamed from: x */
        private void m155453x() {
            this.f178655f = 0;
            this.f178656g = 0;
        }

        /* JADX INFO: renamed from: y */
        public static Builder m155454y() {
            return Builder.m155464p();
        }

        /* JADX INFO: renamed from: z */
        public static Builder m155455z(JvmMethodSignature jvmMethodSignature) {
            return m155454y().mo154316h(jvmMethodSignature);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155454y();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155455z(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f178654d & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178655f);
            }
            if ((this.f178654d & 2) == 2) {
                codedOutputStream.m155857a0(2, this.f178656g);
            }
            codedOutputStream.m155865i0(this.f178653c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178652k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178658i;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178654d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178655f) : 0;
            if ((this.f178654d & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178656g);
            }
            int size = iM155829o + this.f178653c.size();
            this.f178658i = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178657h;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            this.f178657h = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: t */
        public int m155458t() {
            return this.f178656g;
        }

        /* JADX INFO: renamed from: u */
        public int m155459u() {
            return this.f178655f;
        }

        /* JADX INFO: renamed from: v */
        public boolean m155460v() {
            return (this.f178654d & 2) == 2;
        }

        /* JADX INFO: renamed from: w */
        public boolean m155461w() {
            return (this.f178654d & 1) == 1;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface JvmMethodSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class JvmPropertySignature extends GeneratedMessageLite implements JvmPropertySignatureOrBuilder {

        /* JADX INFO: renamed from: m */
        private static final JvmPropertySignature f178662m;

        /* JADX INFO: renamed from: n */
        public static Parser f178663n = new AbstractParser<JvmPropertySignature>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JvmPropertySignature(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178664c;

        /* JADX INFO: renamed from: d */
        private int f178665d;

        /* JADX INFO: renamed from: f */
        private JvmFieldSignature f178666f;

        /* JADX INFO: renamed from: g */
        private JvmMethodSignature f178667g;

        /* JADX INFO: renamed from: h */
        private JvmMethodSignature f178668h;

        /* JADX INFO: renamed from: i */
        private JvmMethodSignature f178669i;

        /* JADX INFO: renamed from: j */
        private JvmMethodSignature f178670j;

        /* JADX INFO: renamed from: k */
        private byte f178671k;

        /* JADX INFO: renamed from: l */
        private int f178672l;

        /* JADX INFO: loaded from: classes14.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<JvmPropertySignature, Builder> implements JvmPropertySignatureOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178673c;

            /* JADX INFO: renamed from: d */
            private JvmFieldSignature f178674d = JvmFieldSignature.m155427s();

            /* JADX INFO: renamed from: f */
            private JvmMethodSignature f178675f = JvmMethodSignature.m155452s();

            /* JADX INFO: renamed from: g */
            private JvmMethodSignature f178676g = JvmMethodSignature.m155452s();

            /* JADX INFO: renamed from: h */
            private JvmMethodSignature f178677h = JvmMethodSignature.m155452s();

            /* JADX INFO: renamed from: i */
            private JvmMethodSignature f178678i = JvmMethodSignature.m155452s();

            private Builder() {
                m155499q();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155498p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155499q() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature build() {
                JvmPropertySignature jvmPropertySignatureM155501n = m155501n();
                if (jvmPropertySignatureM155501n.isInitialized()) {
                    return jvmPropertySignatureM155501n;
                }
                throw AbstractMessageLite.Builder.m155717d(jvmPropertySignatureM155501n);
            }

            /* JADX INFO: renamed from: n */
            public JvmPropertySignature m155501n() {
                JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(this);
                int i3 = this.f178673c;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                jvmPropertySignature.f178666f = this.f178674d;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                jvmPropertySignature.f178667g = this.f178675f;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                jvmPropertySignature.f178668h = this.f178676g;
                if ((i3 & 8) == 8) {
                    i4 |= 8;
                }
                jvmPropertySignature.f178669i = this.f178677h;
                if ((i3 & 16) == 16) {
                    i4 |= 16;
                }
                jvmPropertySignature.f178670j = this.f178678i;
                jvmPropertySignature.f178665d = i4;
                return jvmPropertySignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155498p().mo154316h(m155501n());
            }

            /* JADX INFO: renamed from: r */
            public Builder m155503r(JvmMethodSignature jvmMethodSignature) {
                if ((this.f178673c & 16) != 16 || this.f178678i == JvmMethodSignature.m155452s()) {
                    this.f178678i = jvmMethodSignature;
                } else {
                    this.f178678i = JvmMethodSignature.m155455z(this.f178678i).mo154316h(jvmMethodSignature).m155467n();
                }
                this.f178673c |= 16;
                return this;
            }

            /* JADX INFO: renamed from: s */
            public Builder m155504s(JvmFieldSignature jvmFieldSignature) {
                if ((this.f178673c & 1) != 1 || this.f178674d == JvmFieldSignature.m155427s()) {
                    this.f178674d = jvmFieldSignature;
                } else {
                    this.f178674d = JvmFieldSignature.m155430z(this.f178674d).mo154316h(jvmFieldSignature).m155442n();
                }
                this.f178673c |= 1;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(JvmPropertySignature jvmPropertySignature) {
                if (jvmPropertySignature == JvmPropertySignature.m155483v()) {
                    return this;
                }
                if (jvmPropertySignature.m155486C()) {
                    m155504s(jvmPropertySignature.m155493x());
                }
                if (jvmPropertySignature.m155489F()) {
                    m155509x(jvmPropertySignature.m155484A());
                }
                if (jvmPropertySignature.m155487D()) {
                    m155507v(jvmPropertySignature.m155494y());
                }
                if (jvmPropertySignature.m155488E()) {
                    m155508w(jvmPropertySignature.m155495z());
                }
                if (jvmPropertySignature.m155485B()) {
                    m155503r(jvmPropertySignature.m155492w());
                }
                m155923i(m155922f().m155741b(jvmPropertySignature.f178664c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                JvmPropertySignature jvmPropertySignature = null;
                try {
                    try {
                        JvmPropertySignature jvmPropertySignature2 = (JvmPropertySignature) JvmPropertySignature.f178663n.mo154293d(codedInputStream, extensionRegistryLite);
                        if (jvmPropertySignature2 != null) {
                            mo154316h(jvmPropertySignature2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        JvmPropertySignature jvmPropertySignature3 = (JvmPropertySignature) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            jvmPropertySignature = jvmPropertySignature3;
                            if (jvmPropertySignature != null) {
                                mo154316h(jvmPropertySignature);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (jvmPropertySignature != null) {
                        mo154316h(jvmPropertySignature);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public Builder m155507v(JvmMethodSignature jvmMethodSignature) {
                if ((this.f178673c & 4) != 4 || this.f178676g == JvmMethodSignature.m155452s()) {
                    this.f178676g = jvmMethodSignature;
                } else {
                    this.f178676g = JvmMethodSignature.m155455z(this.f178676g).mo154316h(jvmMethodSignature).m155467n();
                }
                this.f178673c |= 4;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public Builder m155508w(JvmMethodSignature jvmMethodSignature) {
                if ((this.f178673c & 8) != 8 || this.f178677h == JvmMethodSignature.m155452s()) {
                    this.f178677h = jvmMethodSignature;
                } else {
                    this.f178677h = JvmMethodSignature.m155455z(this.f178677h).mo154316h(jvmMethodSignature).m155467n();
                }
                this.f178673c |= 8;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public Builder m155509x(JvmMethodSignature jvmMethodSignature) {
                if ((this.f178673c & 2) != 2 || this.f178675f == JvmMethodSignature.m155452s()) {
                    this.f178675f = jvmMethodSignature;
                } else {
                    this.f178675f = JvmMethodSignature.m155455z(this.f178675f).mo154316h(jvmMethodSignature).m155467n();
                }
                this.f178673c |= 2;
                return this;
            }
        }

        static {
            JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(true);
            f178662m = jvmPropertySignature;
            jvmPropertySignature.m155473G();
        }

        private JvmPropertySignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178671k = (byte) -1;
            this.f178672l = -1;
            m155473G();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 10) {
                                JvmFieldSignature.Builder builder = (this.f178665d & 1) == 1 ? this.f178666f.toBuilder() : null;
                                JvmFieldSignature jvmFieldSignature = (JvmFieldSignature) codedInputStream.m155800u(JvmFieldSignature.f178641k, extensionRegistryLite);
                                this.f178666f = jvmFieldSignature;
                                if (builder != null) {
                                    builder.mo154316h(jvmFieldSignature);
                                    this.f178666f = builder.m155442n();
                                }
                                this.f178665d |= 1;
                            } else if (iM155779K == 18) {
                                JvmMethodSignature.Builder builder2 = (this.f178665d & 2) == 2 ? this.f178667g.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature = (JvmMethodSignature) codedInputStream.m155800u(JvmMethodSignature.f178652k, extensionRegistryLite);
                                this.f178667g = jvmMethodSignature;
                                if (builder2 != null) {
                                    builder2.mo154316h(jvmMethodSignature);
                                    this.f178667g = builder2.m155467n();
                                }
                                this.f178665d |= 2;
                            } else if (iM155779K == 26) {
                                JvmMethodSignature.Builder builder3 = (this.f178665d & 4) == 4 ? this.f178668h.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature2 = (JvmMethodSignature) codedInputStream.m155800u(JvmMethodSignature.f178652k, extensionRegistryLite);
                                this.f178668h = jvmMethodSignature2;
                                if (builder3 != null) {
                                    builder3.mo154316h(jvmMethodSignature2);
                                    this.f178668h = builder3.m155467n();
                                }
                                this.f178665d |= 4;
                            } else if (iM155779K == 34) {
                                JvmMethodSignature.Builder builder4 = (this.f178665d & 8) == 8 ? this.f178669i.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature3 = (JvmMethodSignature) codedInputStream.m155800u(JvmMethodSignature.f178652k, extensionRegistryLite);
                                this.f178669i = jvmMethodSignature3;
                                if (builder4 != null) {
                                    builder4.mo154316h(jvmMethodSignature3);
                                    this.f178669i = builder4.m155467n();
                                }
                                this.f178665d |= 8;
                            } else if (iM155779K == 42) {
                                JvmMethodSignature.Builder builder5 = (this.f178665d & 16) == 16 ? this.f178670j.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature4 = (JvmMethodSignature) codedInputStream.m155800u(JvmMethodSignature.f178652k, extensionRegistryLite);
                                this.f178670j = jvmMethodSignature4;
                                if (builder5 != null) {
                                    builder5.mo154316h(jvmMethodSignature4);
                                    this.f178670j = builder5.m155467n();
                                }
                                this.f178665d |= 16;
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178664c = outputM155739p.m155758e();
                        }
                        mo155920g();
                        throw th;
                    }
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.m155958j(this);
                } catch (IOException e4) {
                    throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                }
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178664c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private JvmPropertySignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178671k = (byte) -1;
            this.f178672l = -1;
            this.f178664c = builder.m155922f();
        }

        private JvmPropertySignature(boolean z2) {
            this.f178671k = (byte) -1;
            this.f178672l = -1;
            this.f178664c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: G */
        private void m155473G() {
            this.f178666f = JvmFieldSignature.m155427s();
            this.f178667g = JvmMethodSignature.m155452s();
            this.f178668h = JvmMethodSignature.m155452s();
            this.f178669i = JvmMethodSignature.m155452s();
            this.f178670j = JvmMethodSignature.m155452s();
        }

        /* JADX INFO: renamed from: H */
        public static Builder m155474H() {
            return Builder.m155498p();
        }

        /* JADX INFO: renamed from: I */
        public static Builder m155475I(JvmPropertySignature jvmPropertySignature) {
            return m155474H().mo154316h(jvmPropertySignature);
        }

        /* JADX INFO: renamed from: v */
        public static JvmPropertySignature m155483v() {
            return f178662m;
        }

        /* JADX INFO: renamed from: A */
        public JvmMethodSignature m155484A() {
            return this.f178667g;
        }

        /* JADX INFO: renamed from: B */
        public boolean m155485B() {
            return (this.f178665d & 16) == 16;
        }

        /* JADX INFO: renamed from: C */
        public boolean m155486C() {
            return (this.f178665d & 1) == 1;
        }

        /* JADX INFO: renamed from: D */
        public boolean m155487D() {
            return (this.f178665d & 4) == 4;
        }

        /* JADX INFO: renamed from: E */
        public boolean m155488E() {
            return (this.f178665d & 8) == 8;
        }

        /* JADX INFO: renamed from: F */
        public boolean m155489F() {
            return (this.f178665d & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155474H();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155475I(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f178665d & 1) == 1) {
                codedOutputStream.m155860d0(1, this.f178666f);
            }
            if ((this.f178665d & 2) == 2) {
                codedOutputStream.m155860d0(2, this.f178667g);
            }
            if ((this.f178665d & 4) == 4) {
                codedOutputStream.m155860d0(3, this.f178668h);
            }
            if ((this.f178665d & 8) == 8) {
                codedOutputStream.m155860d0(4, this.f178669i);
            }
            if ((this.f178665d & 16) == 16) {
                codedOutputStream.m155860d0(5, this.f178670j);
            }
            codedOutputStream.m155865i0(this.f178664c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178663n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178672l;
            if (i3 != -1) {
                return i3;
            }
            int iM155833s = (this.f178665d & 1) == 1 ? CodedOutputStream.m155833s(1, this.f178666f) : 0;
            if ((this.f178665d & 2) == 2) {
                iM155833s += CodedOutputStream.m155833s(2, this.f178667g);
            }
            if ((this.f178665d & 4) == 4) {
                iM155833s += CodedOutputStream.m155833s(3, this.f178668h);
            }
            if ((this.f178665d & 8) == 8) {
                iM155833s += CodedOutputStream.m155833s(4, this.f178669i);
            }
            if ((this.f178665d & 16) == 16) {
                iM155833s += CodedOutputStream.m155833s(5, this.f178670j);
            }
            int size = iM155833s + this.f178664c.size();
            this.f178672l = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178671k;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            this.f178671k = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: w */
        public JvmMethodSignature m155492w() {
            return this.f178670j;
        }

        /* JADX INFO: renamed from: x */
        public JvmFieldSignature m155493x() {
            return this.f178666f;
        }

        /* JADX INFO: renamed from: y */
        public JvmMethodSignature m155494y() {
            return this.f178668h;
        }

        /* JADX INFO: renamed from: z */
        public JvmMethodSignature m155495z() {
            return this.f178669i;
        }
    }

    public interface JvmPropertySignatureOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class StringTableTypes extends GeneratedMessageLite implements StringTableTypesOrBuilder {

        /* JADX INFO: renamed from: j */
        private static final StringTableTypes f178679j;

        /* JADX INFO: renamed from: k */
        public static Parser f178680k = new AbstractParser<StringTableTypes>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTableTypes mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new StringTableTypes(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178681c;

        /* JADX INFO: renamed from: d */
        private List f178682d;

        /* JADX INFO: renamed from: f */
        private List f178683f;

        /* JADX INFO: renamed from: g */
        private int f178684g;

        /* JADX INFO: renamed from: h */
        private byte f178685h;

        /* JADX INFO: renamed from: i */
        private int f178686i;

        /* JADX INFO: loaded from: classes12.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StringTableTypes, Builder> implements StringTableTypesOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178687c;

            /* JADX INFO: renamed from: d */
            private List f178688d = Collections.emptyList();

            /* JADX INFO: renamed from: f */
            private List f178689f = Collections.emptyList();

            private Builder() {
                m155529s();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155526p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155527q() {
                if ((this.f178687c & 2) != 2) {
                    this.f178689f = new ArrayList(this.f178689f);
                    this.f178687c |= 2;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m155528r() {
                if ((this.f178687c & 1) != 1) {
                    this.f178688d = new ArrayList(this.f178688d);
                    this.f178687c |= 1;
                }
            }

            /* JADX INFO: renamed from: s */
            private void m155529s() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTableTypes build() {
                StringTableTypes stringTableTypesM155531n = m155531n();
                if (stringTableTypesM155531n.isInitialized()) {
                    return stringTableTypesM155531n;
                }
                throw AbstractMessageLite.Builder.m155717d(stringTableTypesM155531n);
            }

            /* JADX INFO: renamed from: n */
            public StringTableTypes m155531n() {
                StringTableTypes stringTableTypes = new StringTableTypes(this);
                if ((this.f178687c & 1) == 1) {
                    this.f178688d = Collections.unmodifiableList(this.f178688d);
                    this.f178687c &= -2;
                }
                stringTableTypes.f178682d = this.f178688d;
                if ((this.f178687c & 2) == 2) {
                    this.f178689f = Collections.unmodifiableList(this.f178689f);
                    this.f178687c &= -3;
                }
                stringTableTypes.f178683f = this.f178689f;
                return stringTableTypes;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155526p().mo154316h(m155531n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(StringTableTypes stringTableTypes) {
                if (stringTableTypes == StringTableTypes.m155516t()) {
                    return this;
                }
                if (!stringTableTypes.f178682d.isEmpty()) {
                    if (this.f178688d.isEmpty()) {
                        this.f178688d = stringTableTypes.f178682d;
                        this.f178687c &= -2;
                    } else {
                        m155528r();
                        this.f178688d.addAll(stringTableTypes.f178682d);
                    }
                }
                if (!stringTableTypes.f178683f.isEmpty()) {
                    if (this.f178689f.isEmpty()) {
                        this.f178689f = stringTableTypes.f178683f;
                        this.f178687c &= -3;
                    } else {
                        m155527q();
                        this.f178689f.addAll(stringTableTypes.f178683f);
                    }
                }
                m155923i(m155922f().m155741b(stringTableTypes.f178681c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                StringTableTypes stringTableTypes = null;
                try {
                    try {
                        StringTableTypes stringTableTypes2 = (StringTableTypes) StringTableTypes.f178680k.mo154293d(codedInputStream, extensionRegistryLite);
                        if (stringTableTypes2 != null) {
                            mo154316h(stringTableTypes2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        StringTableTypes stringTableTypes3 = (StringTableTypes) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            stringTableTypes = stringTableTypes3;
                            if (stringTableTypes != null) {
                                mo154316h(stringTableTypes);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (stringTableTypes != null) {
                        mo154316h(stringTableTypes);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        public static final class Record extends GeneratedMessageLite implements RecordOrBuilder {

            /* JADX INFO: renamed from: p */
            private static final Record f178690p;

            /* JADX INFO: renamed from: q */
            public static Parser f178691q = new AbstractParser<Record>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Record mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Record(codedInputStream, extensionRegistryLite);
                }
            };

            /* JADX INFO: renamed from: c */
            private final ByteString f178692c;

            /* JADX INFO: renamed from: d */
            private int f178693d;

            /* JADX INFO: renamed from: f */
            private int f178694f;

            /* JADX INFO: renamed from: g */
            private int f178695g;

            /* JADX INFO: renamed from: h */
            private Object f178696h;

            /* JADX INFO: renamed from: i */
            private Operation f178697i;

            /* JADX INFO: renamed from: j */
            private List f178698j;

            /* JADX INFO: renamed from: k */
            private int f178699k;

            /* JADX INFO: renamed from: l */
            private List f178700l;

            /* JADX INFO: renamed from: m */
            private int f178701m;

            /* JADX INFO: renamed from: n */
            private byte f178702n;

            /* JADX INFO: renamed from: o */
            private int f178703o;

            /* JADX INFO: loaded from: classes6.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Record, Builder> implements RecordOrBuilder {

                /* JADX INFO: renamed from: c */
                private int f178704c;

                /* JADX INFO: renamed from: f */
                private int f178706f;

                /* JADX INFO: renamed from: d */
                private int f178705d = 1;

                /* JADX INFO: renamed from: g */
                private Object f178707g = "";

                /* JADX INFO: renamed from: h */
                private Operation f178708h = Operation.NONE;

                /* JADX INFO: renamed from: i */
                private List f178709i = Collections.emptyList();

                /* JADX INFO: renamed from: j */
                private List f178710j = Collections.emptyList();

                private Builder() {
                    m155570s();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: p */
                public static Builder m155567p() {
                    return new Builder();
                }

                /* JADX INFO: renamed from: q */
                private void m155568q() {
                    if ((this.f178704c & 32) != 32) {
                        this.f178710j = new ArrayList(this.f178710j);
                        this.f178704c |= 32;
                    }
                }

                /* JADX INFO: renamed from: r */
                private void m155569r() {
                    if ((this.f178704c & 16) != 16) {
                        this.f178709i = new ArrayList(this.f178709i);
                        this.f178704c |= 16;
                    }
                }

                /* JADX INFO: renamed from: s */
                private void m155570s() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Record build() {
                    Record recordM155572n = m155572n();
                    if (recordM155572n.isInitialized()) {
                        return recordM155572n;
                    }
                    throw AbstractMessageLite.Builder.m155717d(recordM155572n);
                }

                /* JADX INFO: renamed from: n */
                public Record m155572n() {
                    Record record = new Record(this);
                    int i3 = this.f178704c;
                    int i4 = (i3 & 1) != 1 ? 0 : 1;
                    record.f178694f = this.f178705d;
                    if ((i3 & 2) == 2) {
                        i4 |= 2;
                    }
                    record.f178695g = this.f178706f;
                    if ((i3 & 4) == 4) {
                        i4 |= 4;
                    }
                    record.f178696h = this.f178707g;
                    if ((i3 & 8) == 8) {
                        i4 |= 8;
                    }
                    record.f178697i = this.f178708h;
                    if ((this.f178704c & 16) == 16) {
                        this.f178709i = Collections.unmodifiableList(this.f178709i);
                        this.f178704c &= -17;
                    }
                    record.f178698j = this.f178709i;
                    if ((this.f178704c & 32) == 32) {
                        this.f178710j = Collections.unmodifiableList(this.f178710j);
                        this.f178704c &= -33;
                    }
                    record.f178700l = this.f178710j;
                    record.f178693d = i4;
                    return record;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public Builder mo154532n() {
                    return m155567p().mo154316h(m155572n());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
                public Builder mo154316h(Record record) {
                    if (record == Record.m155549z()) {
                        return this;
                    }
                    if (record.m155561L()) {
                        m155578x(record.m155552C());
                    }
                    if (record.m155560K()) {
                        m155577w(record.m155551B());
                    }
                    if (record.m155562M()) {
                        this.f178704c |= 4;
                        this.f178707g = record.f178696h;
                    }
                    if (record.m155559J()) {
                        m155576v(record.m155550A());
                    }
                    if (!record.f178698j.isEmpty()) {
                        if (this.f178709i.isEmpty()) {
                            this.f178709i = record.f178698j;
                            this.f178704c &= -17;
                        } else {
                            m155569r();
                            this.f178709i.addAll(record.f178698j);
                        }
                    }
                    if (!record.f178700l.isEmpty()) {
                        if (this.f178710j.isEmpty()) {
                            this.f178710j = record.f178700l;
                            this.f178704c &= -33;
                        } else {
                            m155568q();
                            this.f178710j.addAll(record.f178700l);
                        }
                    }
                    m155923i(m155922f().m155741b(record.f178692c));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    Record record = null;
                    try {
                        try {
                            Record record2 = (Record) Record.f178691q.mo154293d(codedInputStream, extensionRegistryLite);
                            if (record2 != null) {
                                mo154316h(record2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e3) {
                            Record record3 = (Record) e3.m155957a();
                            try {
                                throw e3;
                            } catch (Throwable th) {
                                th = th;
                                record = record3;
                                if (record != null) {
                                    mo154316h(record);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (record != null) {
                            mo154316h(record);
                        }
                        throw th;
                    }
                }

                /* JADX INFO: renamed from: v */
                public Builder m155576v(Operation operation) {
                    operation.getClass();
                    this.f178704c |= 8;
                    this.f178708h = operation;
                    return this;
                }

                /* JADX INFO: renamed from: w */
                public Builder m155577w(int i3) {
                    this.f178704c |= 2;
                    this.f178706f = i3;
                    return this;
                }

                /* JADX INFO: renamed from: x */
                public Builder m155578x(int i3) {
                    this.f178704c |= 1;
                    this.f178705d = i3;
                    return this;
                }
            }

            /* JADX INFO: loaded from: classes11.dex */
            public enum Operation implements Internal.EnumLite {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);


                /* JADX INFO: renamed from: g */
                private static Internal.EnumLiteMap f178714g = new Internal.EnumLiteMap<Operation>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.Operation.1
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Operation findValueByNumber(int i3) {
                        return Operation.m155579a(i3);
                    }
                };

                /* JADX INFO: renamed from: b */
                private final int f178716b;

                Operation(int i3, int i4) {
                    this.f178716b = i4;
                }

                /* JADX INFO: renamed from: a */
                public static Operation m155579a(int i3) {
                    if (i3 == 0) {
                        return NONE;
                    }
                    if (i3 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i3 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f178716b;
                }
            }

            static {
                Record record = new Record(true);
                f178690p = record;
                record.m155535N();
            }

            private Record(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f178699k = -1;
                this.f178701m = -1;
                this.f178702n = (byte) -1;
                this.f178703o = -1;
                m155535N();
                ByteString.Output outputM155739p = ByteString.m155739p();
                CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
                boolean z2 = false;
                int i3 = 0;
                while (!z2) {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 8) {
                                    this.f178693d |= 1;
                                    this.f178694f = codedInputStream.m155798s();
                                } else if (iM155779K == 16) {
                                    this.f178693d |= 2;
                                    this.f178695g = codedInputStream.m155798s();
                                } else if (iM155779K == 24) {
                                    int iM155793n = codedInputStream.m155793n();
                                    Operation operationM155579a = Operation.m155579a(iM155793n);
                                    if (operationM155579a == null) {
                                        codedOutputStreamM155813J.m155871o0(iM155779K);
                                        codedOutputStreamM155813J.m155871o0(iM155793n);
                                    } else {
                                        this.f178693d |= 8;
                                        this.f178697i = operationM155579a;
                                    }
                                } else if (iM155779K == 32) {
                                    if ((i3 & 16) != 16) {
                                        this.f178698j = new ArrayList();
                                        i3 |= 16;
                                    }
                                    this.f178698j.add(Integer.valueOf(codedInputStream.m155798s()));
                                } else if (iM155779K == 34) {
                                    int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                    if ((i3 & 16) != 16 && codedInputStream.m155786e() > 0) {
                                        this.f178698j = new ArrayList();
                                        i3 |= 16;
                                    }
                                    while (codedInputStream.m155786e() > 0) {
                                        this.f178698j.add(Integer.valueOf(codedInputStream.m155798s()));
                                    }
                                    codedInputStream.m155788i(iM155789j);
                                } else if (iM155779K == 40) {
                                    if ((i3 & 32) != 32) {
                                        this.f178700l = new ArrayList();
                                        i3 |= 32;
                                    }
                                    this.f178700l.add(Integer.valueOf(codedInputStream.m155798s()));
                                } else if (iM155779K == 42) {
                                    int iM155789j2 = codedInputStream.m155789j(codedInputStream.m155770A());
                                    if ((i3 & 32) != 32 && codedInputStream.m155786e() > 0) {
                                        this.f178700l = new ArrayList();
                                        i3 |= 32;
                                    }
                                    while (codedInputStream.m155786e() > 0) {
                                        this.f178700l.add(Integer.valueOf(codedInputStream.m155798s()));
                                    }
                                    codedInputStream.m155788i(iM155789j2);
                                } else if (iM155779K == 50) {
                                    ByteString byteStringM155791l = codedInputStream.m155791l();
                                    this.f178693d |= 4;
                                    this.f178696h = byteStringM155791l;
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (Throwable th) {
                            if ((i3 & 16) == 16) {
                                this.f178698j = Collections.unmodifiableList(this.f178698j);
                            }
                            if ((i3 & 32) == 32) {
                                this.f178700l = Collections.unmodifiableList(this.f178700l);
                            }
                            try {
                                codedOutputStreamM155813J.m155841I();
                            } catch (IOException unused) {
                            } finally {
                                this.f178692c = outputM155739p.m155758e();
                            }
                            mo155920g();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.m155958j(this);
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                }
                if ((i3 & 16) == 16) {
                    this.f178698j = Collections.unmodifiableList(this.f178698j);
                }
                if ((i3 & 32) == 32) {
                    this.f178700l = Collections.unmodifiableList(this.f178700l);
                }
                try {
                    codedOutputStreamM155813J.m155841I();
                } catch (IOException unused2) {
                } finally {
                    this.f178692c = outputM155739p.m155758e();
                }
                mo155920g();
            }

            private Record(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f178699k = -1;
                this.f178701m = -1;
                this.f178702n = (byte) -1;
                this.f178703o = -1;
                this.f178692c = builder.m155922f();
            }

            private Record(boolean z2) {
                this.f178699k = -1;
                this.f178701m = -1;
                this.f178702n = (byte) -1;
                this.f178703o = -1;
                this.f178692c = ByteString.f178886b;
            }

            /* JADX INFO: renamed from: N */
            private void m155535N() {
                this.f178694f = 1;
                this.f178695g = 0;
                this.f178696h = "";
                this.f178697i = Operation.NONE;
                this.f178698j = Collections.emptyList();
                this.f178700l = Collections.emptyList();
            }

            /* JADX INFO: renamed from: O */
            public static Builder m155536O() {
                return Builder.m155567p();
            }

            /* JADX INFO: renamed from: P */
            public static Builder m155537P(Record record) {
                return m155536O().mo154316h(record);
            }

            /* JADX INFO: renamed from: z */
            public static Record m155549z() {
                return f178690p;
            }

            /* JADX INFO: renamed from: A */
            public Operation m155550A() {
                return this.f178697i;
            }

            /* JADX INFO: renamed from: B */
            public int m155551B() {
                return this.f178695g;
            }

            /* JADX INFO: renamed from: C */
            public int m155552C() {
                return this.f178694f;
            }

            /* JADX INFO: renamed from: D */
            public int m155553D() {
                return this.f178700l.size();
            }

            /* JADX INFO: renamed from: E */
            public List m155554E() {
                return this.f178700l;
            }

            /* JADX INFO: renamed from: F */
            public String m155555F() {
                Object obj = this.f178696h;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String strM155752y = byteString.m155752y();
                if (byteString.mo155745m()) {
                    this.f178696h = strM155752y;
                }
                return strM155752y;
            }

            /* JADX INFO: renamed from: G */
            public ByteString m155556G() {
                Object obj = this.f178696h;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringM155738g = ByteString.m155738g((String) obj);
                this.f178696h = byteStringM155738g;
                return byteStringM155738g;
            }

            /* JADX INFO: renamed from: H */
            public int m155557H() {
                return this.f178698j.size();
            }

            /* JADX INFO: renamed from: I */
            public List m155558I() {
                return this.f178698j;
            }

            /* JADX INFO: renamed from: J */
            public boolean m155559J() {
                return (this.f178693d & 8) == 8;
            }

            /* JADX INFO: renamed from: K */
            public boolean m155560K() {
                return (this.f178693d & 2) == 2;
            }

            /* JADX INFO: renamed from: L */
            public boolean m155561L() {
                return (this.f178693d & 1) == 1;
            }

            /* JADX INFO: renamed from: M */
            public boolean m155562M() {
                return (this.f178693d & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m155536O();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m155537P(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: a */
            public void mo154287a(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.f178693d & 1) == 1) {
                    codedOutputStream.m155857a0(1, this.f178694f);
                }
                if ((this.f178693d & 2) == 2) {
                    codedOutputStream.m155857a0(2, this.f178695g);
                }
                if ((this.f178693d & 8) == 8) {
                    codedOutputStream.m155849S(3, this.f178697i.getNumber());
                }
                if (m155558I().size() > 0) {
                    codedOutputStream.m155871o0(34);
                    codedOutputStream.m155871o0(this.f178699k);
                }
                for (int i3 = 0; i3 < this.f178698j.size(); i3++) {
                    codedOutputStream.m155858b0(((Integer) this.f178698j.get(i3)).intValue());
                }
                if (m155554E().size() > 0) {
                    codedOutputStream.m155871o0(42);
                    codedOutputStream.m155871o0(this.f178701m);
                }
                for (int i4 = 0; i4 < this.f178700l.size(); i4++) {
                    codedOutputStream.m155858b0(((Integer) this.f178700l.get(i4)).intValue());
                }
                if ((this.f178693d & 4) == 4) {
                    codedOutputStream.m155845O(6, m155556G());
                }
                codedOutputStream.m155865i0(this.f178692c);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f178691q;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i3 = this.f178703o;
                if (i3 != -1) {
                    return i3;
                }
                int iM155829o = (this.f178693d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178694f) : 0;
                if ((this.f178693d & 2) == 2) {
                    iM155829o += CodedOutputStream.m155829o(2, this.f178695g);
                }
                if ((this.f178693d & 8) == 8) {
                    iM155829o += CodedOutputStream.m155822h(3, this.f178697i.getNumber());
                }
                int iM155830p = 0;
                for (int i4 = 0; i4 < this.f178698j.size(); i4++) {
                    iM155830p += CodedOutputStream.m155830p(((Integer) this.f178698j.get(i4)).intValue());
                }
                int iM155830p2 = iM155829o + iM155830p;
                if (!m155558I().isEmpty()) {
                    iM155830p2 = iM155830p2 + 1 + CodedOutputStream.m155830p(iM155830p);
                }
                this.f178699k = iM155830p;
                int iM155830p3 = 0;
                for (int i5 = 0; i5 < this.f178700l.size(); i5++) {
                    iM155830p3 += CodedOutputStream.m155830p(((Integer) this.f178700l.get(i5)).intValue());
                }
                int iM155818d = iM155830p2 + iM155830p3;
                if (!m155554E().isEmpty()) {
                    iM155818d = iM155818d + 1 + CodedOutputStream.m155830p(iM155830p3);
                }
                this.f178701m = iM155830p3;
                if ((this.f178693d & 4) == 4) {
                    iM155818d += CodedOutputStream.m155818d(6, m155556G());
                }
                int size = iM155818d + this.f178692c.size();
                this.f178703o = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b3 = this.f178702n;
                if (b3 == 1) {
                    return true;
                }
                if (b3 == 0) {
                    return false;
                }
                this.f178702n = (byte) 1;
                return true;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        public interface RecordOrBuilder extends MessageLiteOrBuilder {
        }

        static {
            StringTableTypes stringTableTypes = new StringTableTypes(true);
            f178679j = stringTableTypes;
            stringTableTypes.m155517w();
        }

        private StringTableTypes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178684g = -1;
            this.f178685h = (byte) -1;
            this.f178686i = -1;
            m155517w();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 10) {
                                if ((i3 & 1) != 1) {
                                    this.f178682d = new ArrayList();
                                    i3 |= 1;
                                }
                                this.f178682d.add(codedInputStream.m155800u(Record.f178691q, extensionRegistryLite));
                            } else if (iM155779K == 40) {
                                if ((i3 & 2) != 2) {
                                    this.f178683f = new ArrayList();
                                    i3 |= 2;
                                }
                                this.f178683f.add(Integer.valueOf(codedInputStream.m155798s()));
                            } else if (iM155779K == 42) {
                                int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 2) != 2 && codedInputStream.m155786e() > 0) {
                                    this.f178683f = new ArrayList();
                                    i3 |= 2;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178683f.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j);
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.m155958j(this);
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if ((i3 & 1) == 1) {
                        this.f178682d = Collections.unmodifiableList(this.f178682d);
                    }
                    if ((i3 & 2) == 2) {
                        this.f178683f = Collections.unmodifiableList(this.f178683f);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178681c = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if ((i3 & 1) == 1) {
                this.f178682d = Collections.unmodifiableList(this.f178682d);
            }
            if ((i3 & 2) == 2) {
                this.f178683f = Collections.unmodifiableList(this.f178683f);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178681c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private StringTableTypes(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178684g = -1;
            this.f178685h = (byte) -1;
            this.f178686i = -1;
            this.f178681c = builder.m155922f();
        }

        private StringTableTypes(boolean z2) {
            this.f178684g = -1;
            this.f178685h = (byte) -1;
            this.f178686i = -1;
            this.f178681c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: A */
        public static StringTableTypes m155510A(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (StringTableTypes) f178680k.mo155720a(inputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: t */
        public static StringTableTypes m155516t() {
            return f178679j;
        }

        /* JADX INFO: renamed from: w */
        private void m155517w() {
            this.f178682d = Collections.emptyList();
            this.f178683f = Collections.emptyList();
        }

        /* JADX INFO: renamed from: x */
        public static Builder m155518x() {
            return Builder.m155526p();
        }

        /* JADX INFO: renamed from: y */
        public static Builder m155519y(StringTableTypes stringTableTypes) {
            return m155518x().mo154316h(stringTableTypes);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155519y(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i3 = 0; i3 < this.f178682d.size(); i3++) {
                codedOutputStream.m155860d0(1, (MessageLite) this.f178682d.get(i3));
            }
            if (m155521u().size() > 0) {
                codedOutputStream.m155871o0(42);
                codedOutputStream.m155871o0(this.f178684g);
            }
            for (int i4 = 0; i4 < this.f178683f.size(); i4++) {
                codedOutputStream.m155858b0(((Integer) this.f178683f.get(i4)).intValue());
            }
            codedOutputStream.m155865i0(this.f178681c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178680k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178686i;
            if (i3 != -1) {
                return i3;
            }
            int iM155833s = 0;
            for (int i4 = 0; i4 < this.f178682d.size(); i4++) {
                iM155833s += CodedOutputStream.m155833s(1, (MessageLite) this.f178682d.get(i4));
            }
            int iM155830p = 0;
            for (int i5 = 0; i5 < this.f178683f.size(); i5++) {
                iM155830p += CodedOutputStream.m155830p(((Integer) this.f178683f.get(i5)).intValue());
            }
            int iM155830p2 = iM155833s + iM155830p;
            if (!m155521u().isEmpty()) {
                iM155830p2 = iM155830p2 + 1 + CodedOutputStream.m155830p(iM155830p);
            }
            this.f178684g = iM155830p;
            int size = iM155830p2 + this.f178681c.size();
            this.f178686i = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178685h;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            this.f178685h = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: u */
        public List m155521u() {
            return this.f178683f;
        }

        /* JADX INFO: renamed from: v */
        public List m155522v() {
            return this.f178682d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155518x();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface StringTableTypesOrBuilder extends MessageLiteOrBuilder {
    }

    static {
        ProtoBuf.Constructor constructorM154542E = ProtoBuf.Constructor.m154542E();
        JvmMethodSignature jvmMethodSignatureM155452s = JvmMethodSignature.m155452s();
        JvmMethodSignature jvmMethodSignatureM155452s2 = JvmMethodSignature.m155452s();
        WireFormat.FieldType fieldType = WireFormat.FieldType.f179016o;
        f178626a = GeneratedMessageLite.m155918k(constructorM154542E, jvmMethodSignatureM155452s, jvmMethodSignatureM155452s2, null, 100, fieldType, JvmMethodSignature.class);
        f178627b = GeneratedMessageLite.m155918k(ProtoBuf.Function.m154720X(), JvmMethodSignature.m155452s(), JvmMethodSignature.m155452s(), null, 100, fieldType, JvmMethodSignature.class);
        ProtoBuf.Function functionM154720X = ProtoBuf.Function.m154720X();
        WireFormat.FieldType fieldType2 = WireFormat.FieldType.f179010i;
        f178628c = GeneratedMessageLite.m155918k(functionM154720X, 0, null, null, 101, fieldType2, Integer.class);
        f178629d = GeneratedMessageLite.m155918k(ProtoBuf.Property.m154884V(), JvmPropertySignature.m155483v(), JvmPropertySignature.m155483v(), null, 100, fieldType, JvmPropertySignature.class);
        f178630e = GeneratedMessageLite.m155918k(ProtoBuf.Property.m154884V(), 0, null, null, 101, fieldType2, Integer.class);
        f178631f = GeneratedMessageLite.m155917i(ProtoBuf.Type.m155032U(), ProtoBuf.Annotation.m154283w(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f178632g = GeneratedMessageLite.m155918k(ProtoBuf.Type.m155032U(), Boolean.FALSE, null, null, 101, WireFormat.FieldType.f179013l, Boolean.class);
        f178633h = GeneratedMessageLite.m155917i(ProtoBuf.TypeParameter.m155191H(), ProtoBuf.Annotation.m154283w(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f178634i = GeneratedMessageLite.m155918k(ProtoBuf.Class.m154443w0(), 0, null, null, 101, fieldType2, Integer.class);
        f178635j = GeneratedMessageLite.m155917i(ProtoBuf.Class.m154443w0(), ProtoBuf.Property.m154884V(), null, 102, fieldType, false, ProtoBuf.Property.class);
        f178636k = GeneratedMessageLite.m155918k(ProtoBuf.Class.m154443w0(), 0, null, null, InterfaceC13347c3.d.b.f99513d, fieldType2, Integer.class);
        f178637l = GeneratedMessageLite.m155918k(ProtoBuf.Class.m154443w0(), 0, null, null, 104, fieldType2, Integer.class);
        f178638m = GeneratedMessageLite.m155918k(ProtoBuf.Package.m154792H(), 0, null, null, 101, fieldType2, Integer.class);
        f178639n = GeneratedMessageLite.m155917i(ProtoBuf.Package.m154792H(), ProtoBuf.Property.m154884V(), null, 102, fieldType, false, ProtoBuf.Property.class);
    }

    /* JADX INFO: renamed from: a */
    public static void m155422a(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.m155885a(f178626a);
        extensionRegistryLite.m155885a(f178627b);
        extensionRegistryLite.m155885a(f178628c);
        extensionRegistryLite.m155885a(f178629d);
        extensionRegistryLite.m155885a(f178630e);
        extensionRegistryLite.m155885a(f178631f);
        extensionRegistryLite.m155885a(f178632g);
        extensionRegistryLite.m155885a(f178633h);
        extensionRegistryLite.m155885a(f178634i);
        extensionRegistryLite.m155885a(f178635j);
        extensionRegistryLite.m155885a(f178636k);
        extensionRegistryLite.m155885a(f178637l);
        extensionRegistryLite.m155885a(f178638m);
        extensionRegistryLite.m155885a(f178639n);
    }
}
