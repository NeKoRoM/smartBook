package kotlin.reflect.jvm.internal.impl.metadata;

import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
public final class ProtoBuf {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Annotation extends GeneratedMessageLite implements AnnotationOrBuilder {

        /* JADX INFO: renamed from: j */
        private static final Annotation f177995j;

        /* JADX INFO: renamed from: k */
        public static Parser f177996k = new AbstractParser<Annotation>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Annotation mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Annotation(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f177997c;

        /* JADX INFO: renamed from: d */
        private int f177998d;

        /* JADX INFO: renamed from: f */
        private int f177999f;

        /* JADX INFO: renamed from: g */
        private List f178000g;

        /* JADX INFO: renamed from: h */
        private byte f178001h;

        /* JADX INFO: renamed from: i */
        private int f178002i;

        /* JADX INFO: loaded from: classes3.dex */
        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* JADX INFO: renamed from: j */
            private static final Argument f178003j;

            /* JADX INFO: renamed from: k */
            public static Parser f178004k = new AbstractParser<Argument>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            };

            /* JADX INFO: renamed from: c */
            private final ByteString f178005c;

            /* JADX INFO: renamed from: d */
            private int f178006d;

            /* JADX INFO: renamed from: f */
            private int f178007f;

            /* JADX INFO: renamed from: g */
            private Value f178008g;

            /* JADX INFO: renamed from: h */
            private byte f178009h;

            /* JADX INFO: renamed from: i */
            private int f178010i;

            /* JADX INFO: loaded from: classes6.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* JADX INFO: renamed from: c */
                private int f178011c;

                /* JADX INFO: renamed from: d */
                private int f178012d;

                /* JADX INFO: renamed from: f */
                private Value f178013f = Value.m154327I();

                private Builder() {
                    m154312q();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: p */
                public static Builder m154311p() {
                    return new Builder();
                }

                /* JADX INFO: renamed from: q */
                private void m154312q() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument build() {
                    Argument argumentM154319n = m154319n();
                    if (argumentM154319n.isInitialized()) {
                        return argumentM154319n;
                    }
                    throw AbstractMessageLite.Builder.m155717d(argumentM154319n);
                }

                /* JADX INFO: renamed from: n */
                public Argument m154319n() {
                    Argument argument = new Argument(this);
                    int i3 = this.f178011c;
                    int i4 = (i3 & 1) != 1 ? 0 : 1;
                    argument.f178007f = this.f178012d;
                    if ((i3 & 2) == 2) {
                        i4 |= 2;
                    }
                    argument.f178008g = this.f178013f;
                    argument.f178006d = i4;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder mo154532n() {
                    return m154311p().mo154316h(m154319n());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
                public Builder mo154316h(Argument argument) {
                    if (argument == Argument.m154299s()) {
                        return this;
                    }
                    if (argument.m154307v()) {
                        m154324u(argument.m154305t());
                    }
                    if (argument.m154308w()) {
                        m154323t(argument.m154306u());
                    }
                    m155923i(m155922f().m155741b(argument.f178005c));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    Argument argument = null;
                    try {
                        try {
                            Argument argument2 = (Argument) Argument.f178004k.mo154293d(codedInputStream, extensionRegistryLite);
                            if (argument2 != null) {
                                mo154316h(argument2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e3) {
                            Argument argument3 = (Argument) e3.m155957a();
                            try {
                                throw e3;
                            } catch (Throwable th) {
                                th = th;
                                argument = argument3;
                                if (argument != null) {
                                    mo154316h(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (argument != null) {
                            mo154316h(argument);
                        }
                        throw th;
                    }
                }

                /* JADX INFO: renamed from: t */
                public Builder m154323t(Value value) {
                    if ((this.f178011c & 2) != 2 || this.f178013f == Value.m154327I()) {
                        this.f178013f = value;
                    } else {
                        this.f178013f = Value.m154330c0(this.f178013f).mo154316h(value).m154378n();
                    }
                    this.f178011c |= 2;
                    return this;
                }

                /* JADX INFO: renamed from: u */
                public Builder m154324u(int i3) {
                    this.f178011c |= 1;
                    this.f178012d = i3;
                    return this;
                }
            }

            /* JADX INFO: loaded from: classes7.dex */
            public static final class Value extends GeneratedMessageLite implements ValueOrBuilder {

                /* JADX INFO: renamed from: s */
                private static final Value f178014s;

                /* JADX INFO: renamed from: t */
                public static Parser f178015t = new AbstractParser<Value>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.1
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                    public Value mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                        return new Value(codedInputStream, extensionRegistryLite);
                    }
                };

                /* JADX INFO: renamed from: c */
                private final ByteString f178016c;

                /* JADX INFO: renamed from: d */
                private int f178017d;

                /* JADX INFO: renamed from: f */
                private Type f178018f;

                /* JADX INFO: renamed from: g */
                private long f178019g;

                /* JADX INFO: renamed from: h */
                private float f178020h;

                /* JADX INFO: renamed from: i */
                private double f178021i;

                /* JADX INFO: renamed from: j */
                private int f178022j;

                /* JADX INFO: renamed from: k */
                private int f178023k;

                /* JADX INFO: renamed from: l */
                private int f178024l;

                /* JADX INFO: renamed from: m */
                private Annotation f178025m;

                /* JADX INFO: renamed from: n */
                private List f178026n;

                /* JADX INFO: renamed from: o */
                private int f178027o;

                /* JADX INFO: renamed from: p */
                private int f178028p;

                /* JADX INFO: renamed from: q */
                private byte f178029q;

                /* JADX INFO: renamed from: r */
                private int f178030r;

                /* JADX INFO: loaded from: classes8.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {

                    /* JADX INFO: renamed from: c */
                    private int f178031c;

                    /* JADX INFO: renamed from: f */
                    private long f178033f;

                    /* JADX INFO: renamed from: g */
                    private float f178034g;

                    /* JADX INFO: renamed from: h */
                    private double f178035h;

                    /* JADX INFO: renamed from: i */
                    private int f178036i;

                    /* JADX INFO: renamed from: j */
                    private int f178037j;

                    /* JADX INFO: renamed from: k */
                    private int f178038k;

                    /* JADX INFO: renamed from: n */
                    private int f178041n;

                    /* JADX INFO: renamed from: o */
                    private int f178042o;

                    /* JADX INFO: renamed from: d */
                    private Type f178032d = Type.BYTE;

                    /* JADX INFO: renamed from: l */
                    private Annotation f178039l = Annotation.m154283w();

                    /* JADX INFO: renamed from: m */
                    private List f178040m = Collections.emptyList();

                    private Builder() {
                        m154372r();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: p */
                    public static Builder m154370p() {
                        return new Builder();
                    }

                    /* JADX INFO: renamed from: q */
                    private void m154371q() {
                        if ((this.f178031c & 256) != 256) {
                            this.f178040m = new ArrayList(this.f178040m);
                            this.f178031c |= 256;
                        }
                    }

                    /* JADX INFO: renamed from: r */
                    private void m154372r() {
                    }

                    /* JADX INFO: renamed from: A */
                    public Builder m154373A(float f3) {
                        this.f178031c |= 4;
                        this.f178034g = f3;
                        return this;
                    }

                    /* JADX INFO: renamed from: B */
                    public Builder m154374B(long j3) {
                        this.f178031c |= 2;
                        this.f178033f = j3;
                        return this;
                    }

                    /* JADX INFO: renamed from: C */
                    public Builder m154375C(int i3) {
                        this.f178031c |= 16;
                        this.f178036i = i3;
                        return this;
                    }

                    /* JADX INFO: renamed from: D */
                    public Builder m154376D(Type type) {
                        type.getClass();
                        this.f178031c |= 1;
                        this.f178032d = type;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                    public Value build() {
                        Value valueM154378n = m154378n();
                        if (valueM154378n.isInitialized()) {
                            return valueM154378n;
                        }
                        throw AbstractMessageLite.Builder.m155717d(valueM154378n);
                    }

                    /* JADX INFO: renamed from: n */
                    public Value m154378n() {
                        Value value = new Value(this);
                        int i3 = this.f178031c;
                        int i4 = (i3 & 1) != 1 ? 0 : 1;
                        value.f178018f = this.f178032d;
                        if ((i3 & 2) == 2) {
                            i4 |= 2;
                        }
                        value.f178019g = this.f178033f;
                        if ((i3 & 4) == 4) {
                            i4 |= 4;
                        }
                        value.f178020h = this.f178034g;
                        if ((i3 & 8) == 8) {
                            i4 |= 8;
                        }
                        value.f178021i = this.f178035h;
                        if ((i3 & 16) == 16) {
                            i4 |= 16;
                        }
                        value.f178022j = this.f178036i;
                        if ((i3 & 32) == 32) {
                            i4 |= 32;
                        }
                        value.f178023k = this.f178037j;
                        if ((i3 & 64) == 64) {
                            i4 |= 64;
                        }
                        value.f178024l = this.f178038k;
                        if ((i3 & 128) == 128) {
                            i4 |= 128;
                        }
                        value.f178025m = this.f178039l;
                        if ((this.f178031c & 256) == 256) {
                            this.f178040m = Collections.unmodifiableList(this.f178040m);
                            this.f178031c &= -257;
                        }
                        value.f178026n = this.f178040m;
                        if ((i3 & 512) == 512) {
                            i4 |= 256;
                        }
                        value.f178027o = this.f178041n;
                        if ((i3 & 1024) == 1024) {
                            i4 |= 512;
                        }
                        value.f178028p = this.f178042o;
                        value.f178017d = i4;
                        return value;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder mo154532n() {
                        return m154370p().mo154316h(m154378n());
                    }

                    /* JADX INFO: renamed from: s */
                    public Builder m154380s(Annotation annotation) {
                        if ((this.f178031c & 128) != 128 || this.f178039l == Annotation.m154283w()) {
                            this.f178039l = annotation;
                        } else {
                            this.f178039l = Annotation.m154277B(this.f178039l).mo154316h(annotation).m154395n();
                        }
                        this.f178031c |= 128;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
                    public Builder mo154316h(Value value) {
                        if (value == Value.m154327I()) {
                            return this;
                        }
                        if (value.m154365Z()) {
                            m154376D(value.m154355P());
                        }
                        if (value.m154363X()) {
                            m154374B(value.m154353N());
                        }
                        if (value.m154362W()) {
                            m154373A(value.m154352M());
                        }
                        if (value.m154359T()) {
                            m154385x(value.m154349J());
                        }
                        if (value.m154364Y()) {
                            m154375C(value.m154354O());
                        }
                        if (value.m154358S()) {
                            m154384w(value.m154348H());
                        }
                        if (value.m154360U()) {
                            m154386y(value.m154350K());
                        }
                        if (value.m154356Q()) {
                            m154380s(value.m154343C());
                        }
                        if (!value.f178026n.isEmpty()) {
                            if (this.f178040m.isEmpty()) {
                                this.f178040m = value.f178026n;
                                this.f178031c &= -257;
                            } else {
                                m154371q();
                                this.f178040m.addAll(value.f178026n);
                            }
                        }
                        if (value.m154357R()) {
                            m154383v(value.m154344D());
                        }
                        if (value.m154361V()) {
                            m154387z(value.m154351L());
                        }
                        m155923i(m155922f().m155741b(value.f178016c));
                        return this;
                    }

                    /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                    public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                        Value value = null;
                        try {
                            try {
                                Value value2 = (Value) Value.f178015t.mo154293d(codedInputStream, extensionRegistryLite);
                                if (value2 != null) {
                                    mo154316h(value2);
                                }
                                return this;
                            } catch (InvalidProtocolBufferException e3) {
                                Value value3 = (Value) e3.m155957a();
                                try {
                                    throw e3;
                                } catch (Throwable th) {
                                    th = th;
                                    value = value3;
                                    if (value != null) {
                                        mo154316h(value);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (value != null) {
                                mo154316h(value);
                            }
                            throw th;
                        }
                    }

                    /* JADX INFO: renamed from: v */
                    public Builder m154383v(int i3) {
                        this.f178031c |= 512;
                        this.f178041n = i3;
                        return this;
                    }

                    /* JADX INFO: renamed from: w */
                    public Builder m154384w(int i3) {
                        this.f178031c |= 32;
                        this.f178037j = i3;
                        return this;
                    }

                    /* JADX INFO: renamed from: x */
                    public Builder m154385x(double d3) {
                        this.f178031c |= 8;
                        this.f178035h = d3;
                        return this;
                    }

                    /* JADX INFO: renamed from: y */
                    public Builder m154386y(int i3) {
                        this.f178031c |= 64;
                        this.f178038k = i3;
                        return this;
                    }

                    /* JADX INFO: renamed from: z */
                    public Builder m154387z(int i3) {
                        this.f178031c |= 1024;
                        this.f178042o = i3;
                        return this;
                    }
                }

                /* JADX INFO: loaded from: classes14.dex */
                public enum Type implements Internal.EnumLite {
                    BYTE(0, 0),
                    CHAR(1, 1),
                    SHORT(2, 2),
                    INT(3, 3),
                    LONG(4, 4),
                    FLOAT(5, 5),
                    DOUBLE(6, 6),
                    BOOLEAN(7, 7),
                    STRING(8, 8),
                    CLASS(9, 9),
                    ENUM(10, 10),
                    ANNOTATION(11, 11),
                    ARRAY(12, 12);


                    /* JADX INFO: renamed from: q */
                    private static Internal.EnumLiteMap f178056q = new Internal.EnumLiteMap<Type>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Type.1
                        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public Type findValueByNumber(int i3) {
                            return Type.m154388a(i3);
                        }
                    };

                    /* JADX INFO: renamed from: b */
                    private final int f178058b;

                    Type(int i3, int i4) {
                        this.f178058b = i4;
                    }

                    /* JADX INFO: renamed from: a */
                    public static Type m154388a(int i3) {
                        switch (i3) {
                            case 0:
                                return BYTE;
                            case 1:
                                return CHAR;
                            case 2:
                                return SHORT;
                            case 3:
                                return INT;
                            case 4:
                                return LONG;
                            case 5:
                                return FLOAT;
                            case 6:
                                return DOUBLE;
                            case 7:
                                return BOOLEAN;
                            case 8:
                                return STRING;
                            case 9:
                                return CLASS;
                            case 10:
                                return ENUM;
                            case 11:
                                return ANNOTATION;
                            case 12:
                                return ARRAY;
                            default:
                                return null;
                        }
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.f178058b;
                    }
                }

                static {
                    Value value = new Value(true);
                    f178014s = value;
                    value.m154328a0();
                }

                private Value(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    this.f178029q = (byte) -1;
                    this.f178030r = -1;
                    m154328a0();
                    ByteString.Output outputM155739p = ByteString.m155739p();
                    CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
                    boolean z2 = false;
                    char c3 = 0;
                    while (!z2) {
                        try {
                            try {
                                int iM155779K = codedInputStream.m155779K();
                                switch (iM155779K) {
                                    case 0:
                                        break;
                                    case 8:
                                        int iM155793n = codedInputStream.m155793n();
                                        Type typeM154388a = Type.m154388a(iM155793n);
                                        if (typeM154388a == null) {
                                            codedOutputStreamM155813J.m155871o0(iM155779K);
                                            codedOutputStreamM155813J.m155871o0(iM155793n);
                                        } else {
                                            this.f178017d |= 1;
                                            this.f178018f = typeM154388a;
                                            continue;
                                        }
                                        break;
                                    case 16:
                                        this.f178017d |= 2;
                                        this.f178019g = codedInputStream.m155776H();
                                        continue;
                                    case 29:
                                        this.f178017d |= 4;
                                        this.f178020h = codedInputStream.m155796q();
                                        continue;
                                    case 33:
                                        this.f178017d |= 8;
                                        this.f178021i = codedInputStream.m155792m();
                                        continue;
                                    case 40:
                                        this.f178017d |= 16;
                                        this.f178022j = codedInputStream.m155798s();
                                        continue;
                                    case 48:
                                        this.f178017d |= 32;
                                        this.f178023k = codedInputStream.m155798s();
                                        continue;
                                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                        this.f178017d |= 64;
                                        this.f178024l = codedInputStream.m155798s();
                                        continue;
                                    case 66:
                                        Builder builder = (this.f178017d & 128) == 128 ? this.f178025m.toBuilder() : null;
                                        Annotation annotation = (Annotation) codedInputStream.m155800u(Annotation.f177996k, extensionRegistryLite);
                                        this.f178025m = annotation;
                                        if (builder != null) {
                                            builder.mo154316h(annotation);
                                            this.f178025m = builder.m154395n();
                                        }
                                        this.f178017d |= 128;
                                        continue;
                                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                                        if ((c3 & 256) != 256) {
                                            this.f178026n = new ArrayList();
                                            c3 = 256;
                                        }
                                        this.f178026n.add(codedInputStream.m155800u(f178015t, extensionRegistryLite));
                                        continue;
                                    case 80:
                                        this.f178017d |= 512;
                                        this.f178028p = codedInputStream.m155798s();
                                        continue;
                                    case 88:
                                        this.f178017d |= 256;
                                        this.f178027o = codedInputStream.m155798s();
                                        continue;
                                    default:
                                        if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                            break;
                                        }
                                        break;
                                }
                                z2 = true;
                            } catch (Throwable th) {
                                if ((c3 & 256) == 256) {
                                    this.f178026n = Collections.unmodifiableList(this.f178026n);
                                }
                                try {
                                    codedOutputStreamM155813J.m155841I();
                                } catch (IOException unused) {
                                } finally {
                                    this.f178016c = outputM155739p.m155758e();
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
                    if ((c3 & 256) == 256) {
                        this.f178026n = Collections.unmodifiableList(this.f178026n);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused2) {
                    } finally {
                        this.f178016c = outputM155739p.m155758e();
                    }
                    mo155920g();
                }

                private Value(GeneratedMessageLite.Builder builder) {
                    super(builder);
                    this.f178029q = (byte) -1;
                    this.f178030r = -1;
                    this.f178016c = builder.m155922f();
                }

                private Value(boolean z2) {
                    this.f178029q = (byte) -1;
                    this.f178030r = -1;
                    this.f178016c = ByteString.f178886b;
                }

                /* JADX INFO: renamed from: I */
                public static Value m154327I() {
                    return f178014s;
                }

                /* JADX INFO: renamed from: a0 */
                private void m154328a0() {
                    this.f178018f = Type.BYTE;
                    this.f178019g = 0L;
                    this.f178020h = 0.0f;
                    this.f178021i = 0.0d;
                    this.f178022j = 0;
                    this.f178023k = 0;
                    this.f178024l = 0;
                    this.f178025m = Annotation.m154283w();
                    this.f178026n = Collections.emptyList();
                    this.f178027o = 0;
                    this.f178028p = 0;
                }

                /* JADX INFO: renamed from: b0 */
                public static Builder m154329b0() {
                    return Builder.m154370p();
                }

                /* JADX INFO: renamed from: c0 */
                public static Builder m154330c0(Value value) {
                    return m154329b0().mo154316h(value);
                }

                /* JADX INFO: renamed from: C */
                public Annotation m154343C() {
                    return this.f178025m;
                }

                /* JADX INFO: renamed from: D */
                public int m154344D() {
                    return this.f178027o;
                }

                /* JADX INFO: renamed from: E */
                public Value m154345E(int i3) {
                    return (Value) this.f178026n.get(i3);
                }

                /* JADX INFO: renamed from: F */
                public int m154346F() {
                    return this.f178026n.size();
                }

                /* JADX INFO: renamed from: G */
                public List m154347G() {
                    return this.f178026n;
                }

                /* JADX INFO: renamed from: H */
                public int m154348H() {
                    return this.f178023k;
                }

                /* JADX INFO: renamed from: J */
                public double m154349J() {
                    return this.f178021i;
                }

                /* JADX INFO: renamed from: K */
                public int m154350K() {
                    return this.f178024l;
                }

                /* JADX INFO: renamed from: L */
                public int m154351L() {
                    return this.f178028p;
                }

                /* JADX INFO: renamed from: M */
                public float m154352M() {
                    return this.f178020h;
                }

                /* JADX INFO: renamed from: N */
                public long m154353N() {
                    return this.f178019g;
                }

                /* JADX INFO: renamed from: O */
                public int m154354O() {
                    return this.f178022j;
                }

                /* JADX INFO: renamed from: P */
                public Type m154355P() {
                    return this.f178018f;
                }

                /* JADX INFO: renamed from: Q */
                public boolean m154356Q() {
                    return (this.f178017d & 128) == 128;
                }

                /* JADX INFO: renamed from: R */
                public boolean m154357R() {
                    return (this.f178017d & 256) == 256;
                }

                /* JADX INFO: renamed from: S */
                public boolean m154358S() {
                    return (this.f178017d & 32) == 32;
                }

                /* JADX INFO: renamed from: T */
                public boolean m154359T() {
                    return (this.f178017d & 8) == 8;
                }

                /* JADX INFO: renamed from: U */
                public boolean m154360U() {
                    return (this.f178017d & 64) == 64;
                }

                /* JADX INFO: renamed from: V */
                public boolean m154361V() {
                    return (this.f178017d & 512) == 512;
                }

                /* JADX INFO: renamed from: W */
                public boolean m154362W() {
                    return (this.f178017d & 4) == 4;
                }

                /* JADX INFO: renamed from: X */
                public boolean m154363X() {
                    return (this.f178017d & 2) == 2;
                }

                /* JADX INFO: renamed from: Y */
                public boolean m154364Y() {
                    return (this.f178017d & 16) == 16;
                }

                /* JADX INFO: renamed from: Z */
                public boolean m154365Z() {
                    return (this.f178017d & 1) == 1;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* JADX INFO: renamed from: a */
                public void mo154287a(CodedOutputStream codedOutputStream) {
                    getSerializedSize();
                    if ((this.f178017d & 1) == 1) {
                        codedOutputStream.m155849S(1, this.f178018f.getNumber());
                    }
                    if ((this.f178017d & 2) == 2) {
                        codedOutputStream.m155876t0(2, this.f178019g);
                    }
                    if ((this.f178017d & 4) == 4) {
                        codedOutputStream.m155853W(3, this.f178020h);
                    }
                    if ((this.f178017d & 8) == 8) {
                        codedOutputStream.m155847Q(4, this.f178021i);
                    }
                    if ((this.f178017d & 16) == 16) {
                        codedOutputStream.m155857a0(5, this.f178022j);
                    }
                    if ((this.f178017d & 32) == 32) {
                        codedOutputStream.m155857a0(6, this.f178023k);
                    }
                    if ((this.f178017d & 64) == 64) {
                        codedOutputStream.m155857a0(7, this.f178024l);
                    }
                    if ((this.f178017d & 128) == 128) {
                        codedOutputStream.m155860d0(8, this.f178025m);
                    }
                    for (int i3 = 0; i3 < this.f178026n.size(); i3++) {
                        codedOutputStream.m155860d0(9, (MessageLite) this.f178026n.get(i3));
                    }
                    if ((this.f178017d & 512) == 512) {
                        codedOutputStream.m155857a0(10, this.f178028p);
                    }
                    if ((this.f178017d & 256) == 256) {
                        codedOutputStream.m155857a0(11, this.f178027o);
                    }
                    codedOutputStream.m155865i0(this.f178016c);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
                public Builder newBuilderForType() {
                    return m154329b0();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
                public Builder toBuilder() {
                    return m154330c0(this);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public Parser getParserForType() {
                    return f178015t;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public int getSerializedSize() {
                    int i3 = this.f178030r;
                    if (i3 != -1) {
                        return i3;
                    }
                    int iM155822h = (this.f178017d & 1) == 1 ? CodedOutputStream.m155822h(1, this.f178018f.getNumber()) : 0;
                    if ((this.f178017d & 2) == 2) {
                        iM155822h += CodedOutputStream.m155805A(2, this.f178019g);
                    }
                    if ((this.f178017d & 4) == 4) {
                        iM155822h += CodedOutputStream.m155826l(3, this.f178020h);
                    }
                    if ((this.f178017d & 8) == 8) {
                        iM155822h += CodedOutputStream.m155820f(4, this.f178021i);
                    }
                    if ((this.f178017d & 16) == 16) {
                        iM155822h += CodedOutputStream.m155829o(5, this.f178022j);
                    }
                    if ((this.f178017d & 32) == 32) {
                        iM155822h += CodedOutputStream.m155829o(6, this.f178023k);
                    }
                    if ((this.f178017d & 64) == 64) {
                        iM155822h += CodedOutputStream.m155829o(7, this.f178024l);
                    }
                    if ((this.f178017d & 128) == 128) {
                        iM155822h += CodedOutputStream.m155833s(8, this.f178025m);
                    }
                    for (int i4 = 0; i4 < this.f178026n.size(); i4++) {
                        iM155822h += CodedOutputStream.m155833s(9, (MessageLite) this.f178026n.get(i4));
                    }
                    if ((this.f178017d & 512) == 512) {
                        iM155822h += CodedOutputStream.m155829o(10, this.f178028p);
                    }
                    if ((this.f178017d & 256) == 256) {
                        iM155822h += CodedOutputStream.m155829o(11, this.f178027o);
                    }
                    int size = iM155822h + this.f178016c.size();
                    this.f178030r = size;
                    return size;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    byte b3 = this.f178029q;
                    if (b3 == 1) {
                        return true;
                    }
                    if (b3 == 0) {
                        return false;
                    }
                    if (m154356Q() && !m154343C().isInitialized()) {
                        this.f178029q = (byte) 0;
                        return false;
                    }
                    for (int i3 = 0; i3 < m154346F(); i3++) {
                        if (!m154345E(i3).isInitialized()) {
                            this.f178029q = (byte) 0;
                            return false;
                        }
                    }
                    this.f178029q = (byte) 1;
                    return true;
                }
            }

            /* JADX INFO: loaded from: classes8.dex */
            public interface ValueOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                Argument argument = new Argument(true);
                f178003j = argument;
                argument.m154300x();
            }

            private Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f178009h = (byte) -1;
                this.f178010i = -1;
                m154300x();
                ByteString.Output outputM155739p = ByteString.m155739p();
                CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 8) {
                                    this.f178006d |= 1;
                                    this.f178007f = codedInputStream.m155798s();
                                } else if (iM155779K == 18) {
                                    Value.Builder builder = (this.f178006d & 2) == 2 ? this.f178008g.toBuilder() : null;
                                    Value value = (Value) codedInputStream.m155800u(Value.f178015t, extensionRegistryLite);
                                    this.f178008g = value;
                                    if (builder != null) {
                                        builder.mo154316h(value);
                                        this.f178008g = builder.m154378n();
                                    }
                                    this.f178006d |= 2;
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (Throwable th) {
                            try {
                                codedOutputStreamM155813J.m155841I();
                            } catch (IOException unused) {
                            } finally {
                                this.f178005c = outputM155739p.m155758e();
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
                    this.f178005c = outputM155739p.m155758e();
                }
                mo155920g();
            }

            private Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f178009h = (byte) -1;
                this.f178010i = -1;
                this.f178005c = builder.m155922f();
            }

            private Argument(boolean z2) {
                this.f178009h = (byte) -1;
                this.f178010i = -1;
                this.f178005c = ByteString.f178886b;
            }

            /* JADX INFO: renamed from: s */
            public static Argument m154299s() {
                return f178003j;
            }

            /* JADX INFO: renamed from: x */
            private void m154300x() {
                this.f178007f = 0;
                this.f178008g = Value.m154327I();
            }

            /* JADX INFO: renamed from: y */
            public static Builder m154301y() {
                return Builder.m154311p();
            }

            /* JADX INFO: renamed from: z */
            public static Builder m154302z(Argument argument) {
                return m154301y().mo154316h(argument);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m154301y();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m154302z(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: a */
            public void mo154287a(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.f178006d & 1) == 1) {
                    codedOutputStream.m155857a0(1, this.f178007f);
                }
                if ((this.f178006d & 2) == 2) {
                    codedOutputStream.m155860d0(2, this.f178008g);
                }
                codedOutputStream.m155865i0(this.f178005c);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f178004k;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i3 = this.f178010i;
                if (i3 != -1) {
                    return i3;
                }
                int iM155829o = (this.f178006d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178007f) : 0;
                if ((this.f178006d & 2) == 2) {
                    iM155829o += CodedOutputStream.m155833s(2, this.f178008g);
                }
                int size = iM155829o + this.f178005c.size();
                this.f178010i = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b3 = this.f178009h;
                if (b3 == 1) {
                    return true;
                }
                if (b3 == 0) {
                    return false;
                }
                if (!m154307v()) {
                    this.f178009h = (byte) 0;
                    return false;
                }
                if (!m154308w()) {
                    this.f178009h = (byte) 0;
                    return false;
                }
                if (m154306u().isInitialized()) {
                    this.f178009h = (byte) 1;
                    return true;
                }
                this.f178009h = (byte) 0;
                return false;
            }

            /* JADX INFO: renamed from: t */
            public int m154305t() {
                return this.f178007f;
            }

            /* JADX INFO: renamed from: u */
            public Value m154306u() {
                return this.f178008g;
            }

            /* JADX INFO: renamed from: v */
            public boolean m154307v() {
                return (this.f178006d & 1) == 1;
            }

            /* JADX INFO: renamed from: w */
            public boolean m154308w() {
                return (this.f178006d & 2) == 2;
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        /* JADX INFO: loaded from: classes5.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Annotation, Builder> implements AnnotationOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178059c;

            /* JADX INFO: renamed from: d */
            private int f178060d;

            /* JADX INFO: renamed from: f */
            private List f178061f = Collections.emptyList();

            private Builder() {
                m154393r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m154391p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m154392q() {
                if ((this.f178059c & 2) != 2) {
                    this.f178061f = new ArrayList(this.f178061f);
                    this.f178059c |= 2;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m154393r() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Annotation build() {
                Annotation annotationM154395n = m154395n();
                if (annotationM154395n.isInitialized()) {
                    return annotationM154395n;
                }
                throw AbstractMessageLite.Builder.m155717d(annotationM154395n);
            }

            /* JADX INFO: renamed from: n */
            public Annotation m154395n() {
                Annotation annotation = new Annotation(this);
                int i3 = (this.f178059c & 1) != 1 ? 0 : 1;
                annotation.f177999f = this.f178060d;
                if ((this.f178059c & 2) == 2) {
                    this.f178061f = Collections.unmodifiableList(this.f178061f);
                    this.f178059c &= -3;
                }
                annotation.f178000g = this.f178061f;
                annotation.f177998d = i3;
                return annotation;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154391p().mo154316h(m154395n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Annotation annotation) {
                if (annotation == Annotation.m154283w()) {
                    return this;
                }
                if (annotation.m154292y()) {
                    m154399u(annotation.m154291x());
                }
                if (!annotation.f178000g.isEmpty()) {
                    if (this.f178061f.isEmpty()) {
                        this.f178061f = annotation.f178000g;
                        this.f178059c &= -3;
                    } else {
                        m154392q();
                        this.f178061f.addAll(annotation.f178000g);
                    }
                }
                m155923i(m155922f().m155741b(annotation.f177997c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Annotation annotation = null;
                try {
                    try {
                        Annotation annotation2 = (Annotation) Annotation.f177996k.mo154293d(codedInputStream, extensionRegistryLite);
                        if (annotation2 != null) {
                            mo154316h(annotation2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Annotation annotation3 = (Annotation) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            annotation = annotation3;
                            if (annotation != null) {
                                mo154316h(annotation);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (annotation != null) {
                        mo154316h(annotation);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: u */
            public Builder m154399u(int i3) {
                this.f178059c |= 1;
                this.f178060d = i3;
                return this;
            }
        }

        static {
            Annotation annotation = new Annotation(true);
            f177995j = annotation;
            annotation.m154284z();
        }

        private Annotation(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178001h = (byte) -1;
            this.f178002i = -1;
            m154284z();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            char c3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 8) {
                                this.f177998d |= 1;
                                this.f177999f = codedInputStream.m155798s();
                            } else if (iM155779K == 18) {
                                if ((c3 & 2) != 2) {
                                    this.f178000g = new ArrayList();
                                    c3 = 2;
                                }
                                this.f178000g.add(codedInputStream.m155800u(Argument.f178004k, extensionRegistryLite));
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        if ((c3 & 2) == 2) {
                            this.f178000g = Collections.unmodifiableList(this.f178000g);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f177997c = outputM155739p.m155758e();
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
            if ((c3 & 2) == 2) {
                this.f178000g = Collections.unmodifiableList(this.f178000g);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f177997c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Annotation(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178001h = (byte) -1;
            this.f178002i = -1;
            this.f177997c = builder.m155922f();
        }

        private Annotation(boolean z2) {
            this.f178001h = (byte) -1;
            this.f178002i = -1;
            this.f177997c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: A */
        public static Builder m154276A() {
            return Builder.m154391p();
        }

        /* JADX INFO: renamed from: B */
        public static Builder m154277B(Annotation annotation) {
            return m154276A().mo154316h(annotation);
        }

        /* JADX INFO: renamed from: w */
        public static Annotation m154283w() {
            return f177995j;
        }

        /* JADX INFO: renamed from: z */
        private void m154284z() {
            this.f177999f = 0;
            this.f178000g = Collections.emptyList();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154276A();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154277B(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f177998d & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f177999f);
            }
            for (int i3 = 0; i3 < this.f178000g.size(); i3++) {
                codedOutputStream.m155860d0(2, (MessageLite) this.f178000g.get(i3));
            }
            codedOutputStream.m155865i0(this.f177997c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f177996k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178002i;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f177998d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f177999f) : 0;
            for (int i4 = 0; i4 < this.f178000g.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(2, (MessageLite) this.f178000g.get(i4));
            }
            int size = iM155829o + this.f177997c.size();
            this.f178002i = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178001h;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (!m154292y()) {
                this.f178001h = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m154289u(); i3++) {
                if (!m154288t(i3).isInitialized()) {
                    this.f178001h = (byte) 0;
                    return false;
                }
            }
            this.f178001h = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: t */
        public Argument m154288t(int i3) {
            return (Argument) this.f178000g.get(i3);
        }

        /* JADX INFO: renamed from: u */
        public int m154289u() {
            return this.f178000g.size();
        }

        /* JADX INFO: renamed from: v */
        public List m154290v() {
            return this.f178000g;
        }

        /* JADX INFO: renamed from: x */
        public int m154291x() {
            return this.f177999f;
        }

        /* JADX INFO: renamed from: y */
        public boolean m154292y() {
            return (this.f177998d & 1) == 1;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface AnnotationOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Class extends GeneratedMessageLite.ExtendableMessage<Class> implements ClassOrBuilder {

        /* JADX INFO: renamed from: M */
        private static final Class f178062M;

        /* JADX INFO: renamed from: N */
        public static Parser f178063N = new AbstractParser<Class>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Class mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Class(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: A */
        private Type f178064A;

        /* JADX INFO: renamed from: B */
        private int f178065B;

        /* JADX INFO: renamed from: C */
        private List f178066C;

        /* JADX INFO: renamed from: D */
        private int f178067D;

        /* JADX INFO: renamed from: E */
        private List f178068E;

        /* JADX INFO: renamed from: F */
        private List f178069F;

        /* JADX INFO: renamed from: G */
        private int f178070G;

        /* JADX INFO: renamed from: H */
        private TypeTable f178071H;

        /* JADX INFO: renamed from: I */
        private List f178072I;

        /* JADX INFO: renamed from: J */
        private VersionRequirementTable f178073J;

        /* JADX INFO: renamed from: K */
        private byte f178074K;

        /* JADX INFO: renamed from: L */
        private int f178075L;

        /* JADX INFO: renamed from: d */
        private final ByteString f178076d;

        /* JADX INFO: renamed from: f */
        private int f178077f;

        /* JADX INFO: renamed from: g */
        private int f178078g;

        /* JADX INFO: renamed from: h */
        private int f178079h;

        /* JADX INFO: renamed from: i */
        private int f178080i;

        /* JADX INFO: renamed from: j */
        private List f178081j;

        /* JADX INFO: renamed from: k */
        private List f178082k;

        /* JADX INFO: renamed from: l */
        private List f178083l;

        /* JADX INFO: renamed from: m */
        private int f178084m;

        /* JADX INFO: renamed from: n */
        private List f178085n;

        /* JADX INFO: renamed from: o */
        private int f178086o;

        /* JADX INFO: renamed from: p */
        private List f178087p;

        /* JADX INFO: renamed from: q */
        private List f178088q;

        /* JADX INFO: renamed from: r */
        private int f178089r;

        /* JADX INFO: renamed from: s */
        private List f178090s;

        /* JADX INFO: renamed from: t */
        private List f178091t;

        /* JADX INFO: renamed from: u */
        private List f178092u;

        /* JADX INFO: renamed from: v */
        private List f178093v;

        /* JADX INFO: renamed from: w */
        private List f178094w;

        /* JADX INFO: renamed from: x */
        private List f178095x;

        /* JADX INFO: renamed from: y */
        private int f178096y;

        /* JADX INFO: renamed from: z */
        private int f178097z;

        /* JADX INFO: loaded from: classes14.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Class, Builder> implements ClassOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178102f;

            /* JADX INFO: renamed from: h */
            private int f178104h;

            /* JADX INFO: renamed from: i */
            private int f178105i;

            /* JADX INFO: renamed from: v */
            private int f178118v;

            /* JADX INFO: renamed from: x */
            private int f178120x;

            /* JADX INFO: renamed from: g */
            private int f178103g = 6;

            /* JADX INFO: renamed from: j */
            private List f178106j = Collections.emptyList();

            /* JADX INFO: renamed from: k */
            private List f178107k = Collections.emptyList();

            /* JADX INFO: renamed from: l */
            private List f178108l = Collections.emptyList();

            /* JADX INFO: renamed from: m */
            private List f178109m = Collections.emptyList();

            /* JADX INFO: renamed from: n */
            private List f178110n = Collections.emptyList();

            /* JADX INFO: renamed from: o */
            private List f178111o = Collections.emptyList();

            /* JADX INFO: renamed from: p */
            private List f178112p = Collections.emptyList();

            /* JADX INFO: renamed from: q */
            private List f178113q = Collections.emptyList();

            /* JADX INFO: renamed from: r */
            private List f178114r = Collections.emptyList();

            /* JADX INFO: renamed from: s */
            private List f178115s = Collections.emptyList();

            /* JADX INFO: renamed from: t */
            private List f178116t = Collections.emptyList();

            /* JADX INFO: renamed from: u */
            private List f178117u = Collections.emptyList();

            /* JADX INFO: renamed from: w */
            private Type f178119w = Type.m155032U();

            /* JADX INFO: renamed from: y */
            private List f178121y = Collections.emptyList();

            /* JADX INFO: renamed from: z */
            private List f178122z = Collections.emptyList();

            /* JADX INFO: renamed from: A */
            private List f178098A = Collections.emptyList();

            /* JADX INFO: renamed from: B */
            private TypeTable f178099B = TypeTable.m155237t();

            /* JADX INFO: renamed from: C */
            private List f178100C = Collections.emptyList();

            /* JADX INFO: renamed from: D */
            private VersionRequirementTable f178101D = VersionRequirementTable.m155347r();

            private Builder() {
                m154514L();
            }

            /* JADX INFO: renamed from: A */
            private void m154503A() {
                if ((this.f178102f & 262144) != 262144) {
                    this.f178121y = new ArrayList(this.f178121y);
                    this.f178102f |= 262144;
                }
            }

            /* JADX INFO: renamed from: B */
            private void m154504B() {
                if ((this.f178102f & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 1048576) {
                    this.f178098A = new ArrayList(this.f178098A);
                    this.f178102f |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
            }

            /* JADX INFO: renamed from: C */
            private void m154505C() {
                if ((this.f178102f & 524288) != 524288) {
                    this.f178122z = new ArrayList(this.f178122z);
                    this.f178102f |= 524288;
                }
            }

            /* JADX INFO: renamed from: D */
            private void m154506D() {
                if ((this.f178102f & 64) != 64) {
                    this.f178109m = new ArrayList(this.f178109m);
                    this.f178102f |= 64;
                }
            }

            /* JADX INFO: renamed from: E */
            private void m154507E() {
                if ((this.f178102f & C13781a.f101803n) != 2048) {
                    this.f178114r = new ArrayList(this.f178114r);
                    this.f178102f |= C13781a.f101803n;
                }
            }

            /* JADX INFO: renamed from: F */
            private void m154508F() {
                if ((this.f178102f & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                    this.f178117u = new ArrayList(this.f178117u);
                    this.f178102f |= Http2.INITIAL_MAX_FRAME_SIZE;
                }
            }

            /* JADX INFO: renamed from: G */
            private void m154509G() {
                if ((this.f178102f & 32) != 32) {
                    this.f178108l = new ArrayList(this.f178108l);
                    this.f178102f |= 32;
                }
            }

            /* JADX INFO: renamed from: H */
            private void m154510H() {
                if ((this.f178102f & 16) != 16) {
                    this.f178107k = new ArrayList(this.f178107k);
                    this.f178102f |= 16;
                }
            }

            /* JADX INFO: renamed from: I */
            private void m154511I() {
                if ((this.f178102f & 4096) != 4096) {
                    this.f178115s = new ArrayList(this.f178115s);
                    this.f178102f |= 4096;
                }
            }

            /* JADX INFO: renamed from: J */
            private void m154512J() {
                if ((this.f178102f & 8) != 8) {
                    this.f178106j = new ArrayList(this.f178106j);
                    this.f178102f |= 8;
                }
            }

            /* JADX INFO: renamed from: K */
            private void m154513K() {
                if ((this.f178102f & 4194304) != 4194304) {
                    this.f178100C = new ArrayList(this.f178100C);
                    this.f178102f |= 4194304;
                }
            }

            /* JADX INFO: renamed from: L */
            private void m154514L() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m154516u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m154517v() {
                if ((this.f178102f & 512) != 512) {
                    this.f178112p = new ArrayList(this.f178112p);
                    this.f178102f |= 512;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m154518w() {
                if ((this.f178102f & 256) != 256) {
                    this.f178111o = new ArrayList(this.f178111o);
                    this.f178102f |= 256;
                }
            }

            /* JADX INFO: renamed from: x */
            private void m154519x() {
                if ((this.f178102f & 128) != 128) {
                    this.f178110n = new ArrayList(this.f178110n);
                    this.f178102f |= 128;
                }
            }

            /* JADX INFO: renamed from: y */
            private void m154520y() {
                if ((this.f178102f & Segment.SIZE) != 8192) {
                    this.f178116t = new ArrayList(this.f178116t);
                    this.f178102f |= Segment.SIZE;
                }
            }

            /* JADX INFO: renamed from: z */
            private void m154521z() {
                if ((this.f178102f & 1024) != 1024) {
                    this.f178113q = new ArrayList(this.f178113q);
                    this.f178102f |= 1024;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Class r3) {
                if (r3 == Class.m154443w0()) {
                    return this;
                }
                if (r3.m154482j1()) {
                    m154528S(r3.m154448B0());
                }
                if (r3.m154483k1()) {
                    m154529T(r3.m154449C0());
                }
                if (r3.m154481i1()) {
                    m154527R(r3.m154487o0());
                }
                if (!r3.f178081j.isEmpty()) {
                    if (this.f178106j.isEmpty()) {
                        this.f178106j = r3.f178081j;
                        this.f178102f &= -9;
                    } else {
                        m154512J();
                        this.f178106j.addAll(r3.f178081j);
                    }
                }
                if (!r3.f178082k.isEmpty()) {
                    if (this.f178107k.isEmpty()) {
                        this.f178107k = r3.f178082k;
                        this.f178102f &= -17;
                    } else {
                        m154510H();
                        this.f178107k.addAll(r3.f178082k);
                    }
                }
                if (!r3.f178083l.isEmpty()) {
                    if (this.f178108l.isEmpty()) {
                        this.f178108l = r3.f178083l;
                        this.f178102f &= -33;
                    } else {
                        m154509G();
                        this.f178108l.addAll(r3.f178083l);
                    }
                }
                if (!r3.f178085n.isEmpty()) {
                    if (this.f178109m.isEmpty()) {
                        this.f178109m = r3.f178085n;
                        this.f178102f &= -65;
                    } else {
                        m154506D();
                        this.f178109m.addAll(r3.f178085n);
                    }
                }
                if (!r3.f178087p.isEmpty()) {
                    if (this.f178110n.isEmpty()) {
                        this.f178110n = r3.f178087p;
                        this.f178102f &= -129;
                    } else {
                        m154519x();
                        this.f178110n.addAll(r3.f178087p);
                    }
                }
                if (!r3.f178088q.isEmpty()) {
                    if (this.f178111o.isEmpty()) {
                        this.f178111o = r3.f178088q;
                        this.f178102f &= -257;
                    } else {
                        m154518w();
                        this.f178111o.addAll(r3.f178088q);
                    }
                }
                if (!r3.f178090s.isEmpty()) {
                    if (this.f178112p.isEmpty()) {
                        this.f178112p = r3.f178090s;
                        this.f178102f &= -513;
                    } else {
                        m154517v();
                        this.f178112p.addAll(r3.f178090s);
                    }
                }
                if (!r3.f178091t.isEmpty()) {
                    if (this.f178113q.isEmpty()) {
                        this.f178113q = r3.f178091t;
                        this.f178102f &= -1025;
                    } else {
                        m154521z();
                        this.f178113q.addAll(r3.f178091t);
                    }
                }
                if (!r3.f178092u.isEmpty()) {
                    if (this.f178114r.isEmpty()) {
                        this.f178114r = r3.f178092u;
                        this.f178102f &= -2049;
                    } else {
                        m154507E();
                        this.f178114r.addAll(r3.f178092u);
                    }
                }
                if (!r3.f178093v.isEmpty()) {
                    if (this.f178115s.isEmpty()) {
                        this.f178115s = r3.f178093v;
                        this.f178102f &= -4097;
                    } else {
                        m154511I();
                        this.f178115s.addAll(r3.f178093v);
                    }
                }
                if (!r3.f178094w.isEmpty()) {
                    if (this.f178116t.isEmpty()) {
                        this.f178116t = r3.f178094w;
                        this.f178102f &= -8193;
                    } else {
                        m154520y();
                        this.f178116t.addAll(r3.f178094w);
                    }
                }
                if (!r3.f178095x.isEmpty()) {
                    if (this.f178117u.isEmpty()) {
                        this.f178117u = r3.f178095x;
                        this.f178102f &= -16385;
                    } else {
                        m154508F();
                        this.f178117u.addAll(r3.f178095x);
                    }
                }
                if (r3.m154484l1()) {
                    m154530U(r3.m154453G0());
                }
                if (r3.m154485m1()) {
                    m154524O(r3.m154454H0());
                }
                if (r3.m154486n1()) {
                    m154531V(r3.m154455I0());
                }
                if (!r3.f178066C.isEmpty()) {
                    if (this.f178121y.isEmpty()) {
                        this.f178121y = r3.f178066C;
                        this.f178102f &= -262145;
                    } else {
                        m154503A();
                        this.f178121y.addAll(r3.f178066C);
                    }
                }
                if (!r3.f178068E.isEmpty()) {
                    if (this.f178122z.isEmpty()) {
                        this.f178122z = r3.f178068E;
                        this.f178102f &= -524289;
                    } else {
                        m154505C();
                        this.f178122z.addAll(r3.f178068E);
                    }
                }
                if (!r3.f178069F.isEmpty()) {
                    if (this.f178098A.isEmpty()) {
                        this.f178098A = r3.f178069F;
                        this.f178102f &= -1048577;
                    } else {
                        m154504B();
                        this.f178098A.addAll(r3.f178069F);
                    }
                }
                if (r3.m154488o1()) {
                    m154525P(r3.m154478f1());
                }
                if (!r3.f178072I.isEmpty()) {
                    if (this.f178100C.isEmpty()) {
                        this.f178100C = r3.f178072I;
                        this.f178102f &= -4194305;
                    } else {
                        m154513K();
                        this.f178100C.addAll(r3.f178072I);
                    }
                }
                if (r3.m154490p1()) {
                    m154526Q(r3.m154480h1());
                }
                m155927p(r3);
                m155923i(m155922f().m155741b(r3.f178076d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Class r2 = null;
                try {
                    try {
                        Class r3 = (Class) Class.f178063N.mo154293d(codedInputStream, extensionRegistryLite);
                        if (r3 != null) {
                            mo154316h(r3);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Class r4 = (Class) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            r2 = r4;
                            if (r2 != null) {
                                mo154316h(r2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (r2 != null) {
                        mo154316h(r2);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: O */
            public Builder m154524O(Type type) {
                if ((this.f178102f & 65536) != 65536 || this.f178119w == Type.m155032U()) {
                    this.f178119w = type;
                } else {
                    this.f178119w = Type.m155035w0(this.f178119w).mo154316h(type).m155120s();
                }
                this.f178102f |= 65536;
                return this;
            }

            /* JADX INFO: renamed from: P */
            public Builder m154525P(TypeTable typeTable) {
                if ((this.f178102f & 2097152) != 2097152 || this.f178099B == TypeTable.m155237t()) {
                    this.f178099B = typeTable;
                } else {
                    this.f178099B = TypeTable.m155231B(this.f178099B).mo154316h(typeTable).m155252n();
                }
                this.f178102f |= 2097152;
                return this;
            }

            /* JADX INFO: renamed from: Q */
            public Builder m154526Q(VersionRequirementTable versionRequirementTable) {
                if ((this.f178102f & 8388608) != 8388608 || this.f178101D == VersionRequirementTable.m155347r()) {
                    this.f178101D = versionRequirementTable;
                } else {
                    this.f178101D = VersionRequirementTable.m155350w(this.f178101D).mo154316h(versionRequirementTable).m155361n();
                }
                this.f178102f |= 8388608;
                return this;
            }

            /* JADX INFO: renamed from: R */
            public Builder m154527R(int i3) {
                this.f178102f |= 4;
                this.f178105i = i3;
                return this;
            }

            /* JADX INFO: renamed from: S */
            public Builder m154528S(int i3) {
                this.f178102f |= 1;
                this.f178103g = i3;
                return this;
            }

            /* JADX INFO: renamed from: T */
            public Builder m154529T(int i3) {
                this.f178102f |= 2;
                this.f178104h = i3;
                return this;
            }

            /* JADX INFO: renamed from: U */
            public Builder m154530U(int i3) {
                this.f178102f |= 32768;
                this.f178118v = i3;
                return this;
            }

            /* JADX INFO: renamed from: V */
            public Builder m154531V(int i3) {
                this.f178102f |= 131072;
                this.f178120x = i3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Class build() {
                Class classM154534s = m154534s();
                if (classM154534s.isInitialized()) {
                    return classM154534s;
                }
                throw AbstractMessageLite.Builder.m155717d(classM154534s);
            }

            /* JADX INFO: renamed from: s */
            public Class m154534s() {
                Class r2 = new Class(this);
                int i3 = this.f178102f;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                r2.f178078g = this.f178103g;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                r2.f178079h = this.f178104h;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                r2.f178080i = this.f178105i;
                if ((this.f178102f & 8) == 8) {
                    this.f178106j = Collections.unmodifiableList(this.f178106j);
                    this.f178102f &= -9;
                }
                r2.f178081j = this.f178106j;
                if ((this.f178102f & 16) == 16) {
                    this.f178107k = Collections.unmodifiableList(this.f178107k);
                    this.f178102f &= -17;
                }
                r2.f178082k = this.f178107k;
                if ((this.f178102f & 32) == 32) {
                    this.f178108l = Collections.unmodifiableList(this.f178108l);
                    this.f178102f &= -33;
                }
                r2.f178083l = this.f178108l;
                if ((this.f178102f & 64) == 64) {
                    this.f178109m = Collections.unmodifiableList(this.f178109m);
                    this.f178102f &= -65;
                }
                r2.f178085n = this.f178109m;
                if ((this.f178102f & 128) == 128) {
                    this.f178110n = Collections.unmodifiableList(this.f178110n);
                    this.f178102f &= -129;
                }
                r2.f178087p = this.f178110n;
                if ((this.f178102f & 256) == 256) {
                    this.f178111o = Collections.unmodifiableList(this.f178111o);
                    this.f178102f &= -257;
                }
                r2.f178088q = this.f178111o;
                if ((this.f178102f & 512) == 512) {
                    this.f178112p = Collections.unmodifiableList(this.f178112p);
                    this.f178102f &= -513;
                }
                r2.f178090s = this.f178112p;
                if ((this.f178102f & 1024) == 1024) {
                    this.f178113q = Collections.unmodifiableList(this.f178113q);
                    this.f178102f &= -1025;
                }
                r2.f178091t = this.f178113q;
                if ((this.f178102f & C13781a.f101803n) == 2048) {
                    this.f178114r = Collections.unmodifiableList(this.f178114r);
                    this.f178102f &= -2049;
                }
                r2.f178092u = this.f178114r;
                if ((this.f178102f & 4096) == 4096) {
                    this.f178115s = Collections.unmodifiableList(this.f178115s);
                    this.f178102f &= -4097;
                }
                r2.f178093v = this.f178115s;
                if ((this.f178102f & Segment.SIZE) == 8192) {
                    this.f178116t = Collections.unmodifiableList(this.f178116t);
                    this.f178102f &= -8193;
                }
                r2.f178094w = this.f178116t;
                if ((this.f178102f & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                    this.f178117u = Collections.unmodifiableList(this.f178117u);
                    this.f178102f &= -16385;
                }
                r2.f178095x = this.f178117u;
                if ((i3 & 32768) == 32768) {
                    i4 |= 8;
                }
                r2.f178097z = this.f178118v;
                if ((i3 & 65536) == 65536) {
                    i4 |= 16;
                }
                r2.f178064A = this.f178119w;
                if ((i3 & 131072) == 131072) {
                    i4 |= 32;
                }
                r2.f178065B = this.f178120x;
                if ((this.f178102f & 262144) == 262144) {
                    this.f178121y = Collections.unmodifiableList(this.f178121y);
                    this.f178102f &= -262145;
                }
                r2.f178066C = this.f178121y;
                if ((this.f178102f & 524288) == 524288) {
                    this.f178122z = Collections.unmodifiableList(this.f178122z);
                    this.f178102f &= -524289;
                }
                r2.f178068E = this.f178122z;
                if ((this.f178102f & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) == 1048576) {
                    this.f178098A = Collections.unmodifiableList(this.f178098A);
                    this.f178102f &= -1048577;
                }
                r2.f178069F = this.f178098A;
                if ((i3 & 2097152) == 2097152) {
                    i4 |= 64;
                }
                r2.f178071H = this.f178099B;
                if ((this.f178102f & 4194304) == 4194304) {
                    this.f178100C = Collections.unmodifiableList(this.f178100C);
                    this.f178102f &= -4194305;
                }
                r2.f178072I = this.f178100C;
                if ((i3 & 8388608) == 8388608) {
                    i4 |= 128;
                }
                r2.f178073J = this.f178101D;
                r2.f178077f = i4;
                return r2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154516u().mo154316h(m154534s());
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        public enum Kind implements Internal.EnumLite {
            CLASS(0, 0),
            INTERFACE(1, 1),
            ENUM_CLASS(2, 2),
            ENUM_ENTRY(3, 3),
            ANNOTATION_CLASS(4, 4),
            OBJECT(5, 5),
            COMPANION_OBJECT(6, 6);


            /* JADX INFO: renamed from: k */
            private static Internal.EnumLiteMap f178130k = new Internal.EnumLiteMap<Kind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.Kind.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Kind findValueByNumber(int i3) {
                    return Kind.m154536a(i3);
                }
            };

            /* JADX INFO: renamed from: b */
            private final int f178132b;

            Kind(int i3, int i4) {
                this.f178132b = i4;
            }

            /* JADX INFO: renamed from: a */
            public static Kind m154536a(int i3) {
                switch (i3) {
                    case 0:
                        return CLASS;
                    case 1:
                        return INTERFACE;
                    case 2:
                        return ENUM_CLASS;
                    case 3:
                        return ENUM_ENTRY;
                    case 4:
                        return ANNOTATION_CLASS;
                    case 5:
                        return OBJECT;
                    case 6:
                        return COMPANION_OBJECT;
                    default:
                        return null;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f178132b;
            }
        }

        static {
            Class r2 = new Class(true);
            f178062M = r2;
            r2.m154439q1();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Class(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178084m = -1;
            this.f178086o = -1;
            this.f178089r = -1;
            this.f178096y = -1;
            this.f178067D = -1;
            this.f178070G = -1;
            this.f178074K = (byte) -1;
            this.f178075L = -1;
            m154439q1();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        switch (iM155779K) {
                            case 0:
                                z2 = true;
                                continue;
                            case 8:
                                this.f178077f |= 1;
                                this.f178078g = codedInputStream.m155798s();
                                continue;
                            case 16:
                                if ((i3 & 32) != 32) {
                                    this.f178083l = new ArrayList();
                                    i3 |= 32;
                                }
                                this.f178083l.add(Integer.valueOf(codedInputStream.m155798s()));
                                break;
                            case 18:
                                int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 32) != 32 && codedInputStream.m155786e() > 0) {
                                    this.f178083l = new ArrayList();
                                    i3 |= 32;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178083l.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j);
                                break;
                            case 24:
                                this.f178077f |= 2;
                                this.f178079h = codedInputStream.m155798s();
                                break;
                            case 32:
                                this.f178077f |= 4;
                                this.f178080i = codedInputStream.m155798s();
                                break;
                            case 42:
                                if ((i3 & 8) != 8) {
                                    this.f178081j = new ArrayList();
                                    i3 |= 8;
                                }
                                this.f178081j.add(codedInputStream.m155800u(TypeParameter.f178451q, extensionRegistryLite));
                                break;
                            case 50:
                                if ((i3 & 16) != 16) {
                                    this.f178082k = new ArrayList();
                                    i3 |= 16;
                                }
                                this.f178082k.add(codedInputStream.m155800u(Type.f178371x, extensionRegistryLite));
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                if ((i3 & 64) != 64) {
                                    this.f178085n = new ArrayList();
                                    i3 |= 64;
                                }
                                this.f178085n.add(Integer.valueOf(codedInputStream.m155798s()));
                                break;
                            case 58:
                                int iM155789j2 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 64) != 64 && codedInputStream.m155786e() > 0) {
                                    this.f178085n = new ArrayList();
                                    i3 |= 64;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178085n.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j2);
                                break;
                            case 66:
                                if ((i3 & 512) != 512) {
                                    this.f178090s = new ArrayList();
                                    i3 |= 512;
                                }
                                this.f178090s.add(codedInputStream.m155800u(Constructor.f178134m, extensionRegistryLite));
                                break;
                            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                                if ((i3 & 1024) != 1024) {
                                    this.f178091t = new ArrayList();
                                    i3 |= 1024;
                                }
                                this.f178091t.add(codedInputStream.m155800u(Function.f178218y, extensionRegistryLite));
                                break;
                            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                if ((i3 & C13781a.f101803n) != 2048) {
                                    this.f178092u = new ArrayList();
                                    i3 |= C13781a.f101803n;
                                }
                                this.f178092u.add(codedInputStream.m155800u(Property.f178300y, extensionRegistryLite));
                                break;
                            case 90:
                                if ((i3 & 4096) != 4096) {
                                    this.f178093v = new ArrayList();
                                    i3 |= 4096;
                                }
                                this.f178093v.add(codedInputStream.m155800u(TypeAlias.f178426s, extensionRegistryLite));
                                break;
                            case 106:
                                if ((i3 & Segment.SIZE) != 8192) {
                                    this.f178094w = new ArrayList();
                                    i3 |= Segment.SIZE;
                                }
                                this.f178094w.add(codedInputStream.m155800u(EnumEntry.f178182k, extensionRegistryLite));
                                break;
                            case 128:
                                if ((i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                                    this.f178095x = new ArrayList();
                                    i3 |= Http2.INITIAL_MAX_FRAME_SIZE;
                                }
                                this.f178095x.add(Integer.valueOf(codedInputStream.m155798s()));
                                break;
                            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                int iM155789j3 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 16384 && codedInputStream.m155786e() > 0) {
                                    this.f178095x = new ArrayList();
                                    i3 |= Http2.INITIAL_MAX_FRAME_SIZE;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178095x.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j3);
                                break;
                            case 136:
                                this.f178077f |= 8;
                                this.f178097z = codedInputStream.m155798s();
                                break;
                            case 146:
                                Type.Builder builder = (this.f178077f & 16) == 16 ? this.f178064A.toBuilder() : null;
                                Type type = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178064A = type;
                                if (builder != 0) {
                                    builder.mo154316h(type);
                                    this.f178064A = builder.m155120s();
                                }
                                this.f178077f |= 16;
                                break;
                            case 152:
                                this.f178077f |= 32;
                                this.f178065B = codedInputStream.m155798s();
                                break;
                            case 162:
                                if ((i3 & 128) != 128) {
                                    this.f178087p = new ArrayList();
                                    i3 |= 128;
                                }
                                this.f178087p.add(codedInputStream.m155800u(Type.f178371x, extensionRegistryLite));
                                break;
                            case 168:
                                if ((i3 & 256) != 256) {
                                    this.f178088q = new ArrayList();
                                    i3 |= 256;
                                }
                                this.f178088q.add(Integer.valueOf(codedInputStream.m155798s()));
                                break;
                            case 170:
                                int iM155789j4 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 256) != 256 && codedInputStream.m155786e() > 0) {
                                    this.f178088q = new ArrayList();
                                    i3 |= 256;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178088q.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j4);
                                break;
                            case 176:
                                if ((i3 & 262144) != 262144) {
                                    this.f178066C = new ArrayList();
                                    i3 |= 262144;
                                }
                                this.f178066C.add(Integer.valueOf(codedInputStream.m155798s()));
                                break;
                            case 178:
                                int iM155789j5 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 262144) != 262144 && codedInputStream.m155786e() > 0) {
                                    this.f178066C = new ArrayList();
                                    i3 |= 262144;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178066C.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j5);
                                break;
                            case 186:
                                if ((i3 & 524288) != 524288) {
                                    this.f178068E = new ArrayList();
                                    i3 |= 524288;
                                }
                                this.f178068E.add(codedInputStream.m155800u(Type.f178371x, extensionRegistryLite));
                                break;
                            case PsExtractor.AUDIO_STREAM /* 192 */:
                                if ((i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 1048576) {
                                    this.f178069F = new ArrayList();
                                    i3 |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                                }
                                this.f178069F.add(Integer.valueOf(codedInputStream.m155798s()));
                                break;
                            case 194:
                                int iM155789j6 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 1048576 && codedInputStream.m155786e() > 0) {
                                    this.f178069F = new ArrayList();
                                    i3 |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178069F.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j6);
                                break;
                            case 242:
                                TypeTable.Builder builder2 = (this.f178077f & 64) == 64 ? this.f178071H.toBuilder() : null;
                                TypeTable typeTable = (TypeTable) codedInputStream.m155800u(TypeTable.f178477k, extensionRegistryLite);
                                this.f178071H = typeTable;
                                if (builder2 != 0) {
                                    builder2.mo154316h(typeTable);
                                    this.f178071H = builder2.m155252n();
                                }
                                this.f178077f |= 64;
                                break;
                            case 248:
                                if ((i3 & 4194304) != 4194304) {
                                    this.f178072I = new ArrayList();
                                    i3 |= 4194304;
                                }
                                this.f178072I.add(Integer.valueOf(codedInputStream.m155798s()));
                                break;
                            case IronSourceConstants.INTERSTITIAL_DAILY_CAPPED /* 250 */:
                                int iM155789j7 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 4194304) != 4194304 && codedInputStream.m155786e() > 0) {
                                    this.f178072I = new ArrayList();
                                    i3 |= 4194304;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178072I.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j7);
                                break;
                            case 258:
                                VersionRequirementTable.Builder builder3 = (this.f178077f & 128) == 128 ? this.f178073J.toBuilder() : null;
                                VersionRequirementTable versionRequirementTable = (VersionRequirementTable) codedInputStream.m155800u(VersionRequirementTable.f178538i, extensionRegistryLite);
                                this.f178073J = versionRequirementTable;
                                if (builder3 != 0) {
                                    builder3.mo154316h(versionRequirementTable);
                                    this.f178073J = builder3.m155361n();
                                }
                                this.f178077f |= 128;
                                break;
                            default:
                                if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                    z2 = true;
                                }
                                break;
                        }
                    } catch (Throwable th) {
                        if ((i3 & 32) == 32) {
                            this.f178083l = Collections.unmodifiableList(this.f178083l);
                        }
                        if ((i3 & 8) == 8) {
                            this.f178081j = Collections.unmodifiableList(this.f178081j);
                        }
                        if ((i3 & 16) == 16) {
                            this.f178082k = Collections.unmodifiableList(this.f178082k);
                        }
                        if ((i3 & 64) == 64) {
                            this.f178085n = Collections.unmodifiableList(this.f178085n);
                        }
                        if ((i3 & 512) == 512) {
                            this.f178090s = Collections.unmodifiableList(this.f178090s);
                        }
                        if ((i3 & 1024) == 1024) {
                            this.f178091t = Collections.unmodifiableList(this.f178091t);
                        }
                        if ((i3 & C13781a.f101803n) == 2048) {
                            this.f178092u = Collections.unmodifiableList(this.f178092u);
                        }
                        if ((i3 & 4096) == 4096) {
                            this.f178093v = Collections.unmodifiableList(this.f178093v);
                        }
                        if ((i3 & Segment.SIZE) == 8192) {
                            this.f178094w = Collections.unmodifiableList(this.f178094w);
                        }
                        if ((i3 & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                            this.f178095x = Collections.unmodifiableList(this.f178095x);
                        }
                        if ((i3 & 128) == 128) {
                            this.f178087p = Collections.unmodifiableList(this.f178087p);
                        }
                        if ((i3 & 256) == 256) {
                            this.f178088q = Collections.unmodifiableList(this.f178088q);
                        }
                        if ((i3 & 262144) == 262144) {
                            this.f178066C = Collections.unmodifiableList(this.f178066C);
                        }
                        if ((i3 & 524288) == 524288) {
                            this.f178068E = Collections.unmodifiableList(this.f178068E);
                        }
                        if ((i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) == 1048576) {
                            this.f178069F = Collections.unmodifiableList(this.f178069F);
                        }
                        if ((i3 & 4194304) == 4194304) {
                            this.f178072I = Collections.unmodifiableList(this.f178072I);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178076d = outputM155739p.m155758e();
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
            if ((i3 & 32) == 32) {
                this.f178083l = Collections.unmodifiableList(this.f178083l);
            }
            if ((i3 & 8) == 8) {
                this.f178081j = Collections.unmodifiableList(this.f178081j);
            }
            if ((i3 & 16) == 16) {
                this.f178082k = Collections.unmodifiableList(this.f178082k);
            }
            if ((i3 & 64) == 64) {
                this.f178085n = Collections.unmodifiableList(this.f178085n);
            }
            if ((i3 & 512) == 512) {
                this.f178090s = Collections.unmodifiableList(this.f178090s);
            }
            if ((i3 & 1024) == 1024) {
                this.f178091t = Collections.unmodifiableList(this.f178091t);
            }
            if ((i3 & C13781a.f101803n) == 2048) {
                this.f178092u = Collections.unmodifiableList(this.f178092u);
            }
            if ((i3 & 4096) == 4096) {
                this.f178093v = Collections.unmodifiableList(this.f178093v);
            }
            if ((i3 & Segment.SIZE) == 8192) {
                this.f178094w = Collections.unmodifiableList(this.f178094w);
            }
            if ((i3 & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                this.f178095x = Collections.unmodifiableList(this.f178095x);
            }
            if ((i3 & 128) == 128) {
                this.f178087p = Collections.unmodifiableList(this.f178087p);
            }
            if ((i3 & 256) == 256) {
                this.f178088q = Collections.unmodifiableList(this.f178088q);
            }
            if ((i3 & 262144) == 262144) {
                this.f178066C = Collections.unmodifiableList(this.f178066C);
            }
            if ((i3 & 524288) == 524288) {
                this.f178068E = Collections.unmodifiableList(this.f178068E);
            }
            if ((i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) == 1048576) {
                this.f178069F = Collections.unmodifiableList(this.f178069F);
            }
            if ((i3 & 4194304) == 4194304) {
                this.f178072I = Collections.unmodifiableList(this.f178072I);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178076d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Class(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178084m = -1;
            this.f178086o = -1;
            this.f178089r = -1;
            this.f178096y = -1;
            this.f178067D = -1;
            this.f178070G = -1;
            this.f178074K = (byte) -1;
            this.f178075L = -1;
            this.f178076d = extendableBuilder.m155922f();
        }

        private Class(boolean z2) {
            this.f178084m = -1;
            this.f178086o = -1;
            this.f178089r = -1;
            this.f178096y = -1;
            this.f178067D = -1;
            this.f178070G = -1;
            this.f178074K = (byte) -1;
            this.f178075L = -1;
            this.f178076d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: q1 */
        private void m154439q1() {
            this.f178078g = 6;
            this.f178079h = 0;
            this.f178080i = 0;
            this.f178081j = Collections.emptyList();
            this.f178082k = Collections.emptyList();
            this.f178083l = Collections.emptyList();
            this.f178085n = Collections.emptyList();
            this.f178087p = Collections.emptyList();
            this.f178088q = Collections.emptyList();
            this.f178090s = Collections.emptyList();
            this.f178091t = Collections.emptyList();
            this.f178092u = Collections.emptyList();
            this.f178093v = Collections.emptyList();
            this.f178094w = Collections.emptyList();
            this.f178095x = Collections.emptyList();
            this.f178097z = 0;
            this.f178064A = Type.m155032U();
            this.f178065B = 0;
            this.f178066C = Collections.emptyList();
            this.f178068E = Collections.emptyList();
            this.f178069F = Collections.emptyList();
            this.f178071H = TypeTable.m155237t();
            this.f178072I = Collections.emptyList();
            this.f178073J = VersionRequirementTable.m155347r();
        }

        /* JADX INFO: renamed from: r1 */
        public static Builder m154440r1() {
            return Builder.m154516u();
        }

        /* JADX INFO: renamed from: s1 */
        public static Builder m154441s1(Class r2) {
            return m154440r1().mo154316h(r2);
        }

        /* JADX INFO: renamed from: u1 */
        public static Class m154442u1(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Class) f178063N.mo155721b(inputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: w0 */
        public static Class m154443w0() {
            return f178062M;
        }

        /* JADX INFO: renamed from: A0 */
        public List m154447A0() {
            return this.f178094w;
        }

        /* JADX INFO: renamed from: B0 */
        public int m154448B0() {
            return this.f178078g;
        }

        /* JADX INFO: renamed from: C0 */
        public int m154449C0() {
            return this.f178079h;
        }

        /* JADX INFO: renamed from: D0 */
        public Function m154450D0(int i3) {
            return (Function) this.f178091t.get(i3);
        }

        /* JADX INFO: renamed from: E0 */
        public int m154451E0() {
            return this.f178091t.size();
        }

        /* JADX INFO: renamed from: F0 */
        public List m154452F0() {
            return this.f178091t;
        }

        /* JADX INFO: renamed from: G0 */
        public int m154453G0() {
            return this.f178097z;
        }

        /* JADX INFO: renamed from: H0 */
        public Type m154454H0() {
            return this.f178064A;
        }

        /* JADX INFO: renamed from: I0 */
        public int m154455I0() {
            return this.f178065B;
        }

        /* JADX INFO: renamed from: J0 */
        public int m154456J0() {
            return this.f178066C.size();
        }

        /* JADX INFO: renamed from: K0 */
        public List m154457K0() {
            return this.f178066C;
        }

        /* JADX INFO: renamed from: L0 */
        public Type m154458L0(int i3) {
            return (Type) this.f178068E.get(i3);
        }

        /* JADX INFO: renamed from: M0 */
        public int m154459M0() {
            return this.f178068E.size();
        }

        /* JADX INFO: renamed from: N0 */
        public int m154460N0() {
            return this.f178069F.size();
        }

        /* JADX INFO: renamed from: O0 */
        public List m154461O0() {
            return this.f178069F;
        }

        /* JADX INFO: renamed from: P0 */
        public List m154462P0() {
            return this.f178068E;
        }

        /* JADX INFO: renamed from: Q0 */
        public List m154463Q0() {
            return this.f178085n;
        }

        /* JADX INFO: renamed from: R0 */
        public Property m154464R0(int i3) {
            return (Property) this.f178092u.get(i3);
        }

        /* JADX INFO: renamed from: S0 */
        public int m154465S0() {
            return this.f178092u.size();
        }

        /* JADX INFO: renamed from: T0 */
        public List m154466T0() {
            return this.f178092u;
        }

        /* JADX INFO: renamed from: U0 */
        public List m154467U0() {
            return this.f178095x;
        }

        /* JADX INFO: renamed from: V0 */
        public Type m154468V0(int i3) {
            return (Type) this.f178082k.get(i3);
        }

        /* JADX INFO: renamed from: W0 */
        public int m154469W0() {
            return this.f178082k.size();
        }

        /* JADX INFO: renamed from: X0 */
        public List m154470X0() {
            return this.f178083l;
        }

        /* JADX INFO: renamed from: Y0 */
        public List m154471Y0() {
            return this.f178082k;
        }

        /* JADX INFO: renamed from: Z0 */
        public TypeAlias m154472Z0(int i3) {
            return (TypeAlias) this.f178093v.get(i3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178077f & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178078g);
            }
            if (m154470X0().size() > 0) {
                codedOutputStream.m155871o0(18);
                codedOutputStream.m155871o0(this.f178084m);
            }
            for (int i3 = 0; i3 < this.f178083l.size(); i3++) {
                codedOutputStream.m155858b0(((Integer) this.f178083l.get(i3)).intValue());
            }
            if ((this.f178077f & 2) == 2) {
                codedOutputStream.m155857a0(3, this.f178079h);
            }
            if ((this.f178077f & 4) == 4) {
                codedOutputStream.m155857a0(4, this.f178080i);
            }
            for (int i4 = 0; i4 < this.f178081j.size(); i4++) {
                codedOutputStream.m155860d0(5, (MessageLite) this.f178081j.get(i4));
            }
            for (int i5 = 0; i5 < this.f178082k.size(); i5++) {
                codedOutputStream.m155860d0(6, (MessageLite) this.f178082k.get(i5));
            }
            if (m154463Q0().size() > 0) {
                codedOutputStream.m155871o0(58);
                codedOutputStream.m155871o0(this.f178086o);
            }
            for (int i6 = 0; i6 < this.f178085n.size(); i6++) {
                codedOutputStream.m155858b0(((Integer) this.f178085n.get(i6)).intValue());
            }
            for (int i7 = 0; i7 < this.f178090s.size(); i7++) {
                codedOutputStream.m155860d0(8, (MessageLite) this.f178090s.get(i7));
            }
            for (int i8 = 0; i8 < this.f178091t.size(); i8++) {
                codedOutputStream.m155860d0(9, (MessageLite) this.f178091t.get(i8));
            }
            for (int i9 = 0; i9 < this.f178092u.size(); i9++) {
                codedOutputStream.m155860d0(10, (MessageLite) this.f178092u.get(i9));
            }
            for (int i10 = 0; i10 < this.f178093v.size(); i10++) {
                codedOutputStream.m155860d0(11, (MessageLite) this.f178093v.get(i10));
            }
            for (int i11 = 0; i11 < this.f178094w.size(); i11++) {
                codedOutputStream.m155860d0(13, (MessageLite) this.f178094w.get(i11));
            }
            if (m154467U0().size() > 0) {
                codedOutputStream.m155871o0(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                codedOutputStream.m155871o0(this.f178096y);
            }
            for (int i12 = 0; i12 < this.f178095x.size(); i12++) {
                codedOutputStream.m155858b0(((Integer) this.f178095x.get(i12)).intValue());
            }
            if ((this.f178077f & 8) == 8) {
                codedOutputStream.m155857a0(17, this.f178097z);
            }
            if ((this.f178077f & 16) == 16) {
                codedOutputStream.m155860d0(18, this.f178064A);
            }
            if ((this.f178077f & 32) == 32) {
                codedOutputStream.m155857a0(19, this.f178065B);
            }
            for (int i13 = 0; i13 < this.f178087p.size(); i13++) {
                codedOutputStream.m155860d0(20, (MessageLite) this.f178087p.get(i13));
            }
            if (m154496u0().size() > 0) {
                codedOutputStream.m155871o0(170);
                codedOutputStream.m155871o0(this.f178089r);
            }
            for (int i14 = 0; i14 < this.f178088q.size(); i14++) {
                codedOutputStream.m155858b0(((Integer) this.f178088q.get(i14)).intValue());
            }
            if (m154457K0().size() > 0) {
                codedOutputStream.m155871o0(178);
                codedOutputStream.m155871o0(this.f178067D);
            }
            for (int i15 = 0; i15 < this.f178066C.size(); i15++) {
                codedOutputStream.m155858b0(((Integer) this.f178066C.get(i15)).intValue());
            }
            for (int i16 = 0; i16 < this.f178068E.size(); i16++) {
                codedOutputStream.m155860d0(23, (MessageLite) this.f178068E.get(i16));
            }
            if (m154461O0().size() > 0) {
                codedOutputStream.m155871o0(194);
                codedOutputStream.m155871o0(this.f178070G);
            }
            for (int i17 = 0; i17 < this.f178069F.size(); i17++) {
                codedOutputStream.m155858b0(((Integer) this.f178069F.get(i17)).intValue());
            }
            if ((this.f178077f & 64) == 64) {
                codedOutputStream.m155860d0(30, this.f178071H);
            }
            for (int i18 = 0; i18 < this.f178072I.size(); i18++) {
                codedOutputStream.m155857a0(31, ((Integer) this.f178072I.get(i18)).intValue());
            }
            if ((this.f178077f & 128) == 128) {
                codedOutputStream.m155860d0(32, this.f178073J);
            }
            extensionWriterM155936v.m155937a(19000, codedOutputStream);
            codedOutputStream.m155865i0(this.f178076d);
        }

        /* JADX INFO: renamed from: a1 */
        public int m154473a1() {
            return this.f178093v.size();
        }

        /* JADX INFO: renamed from: b1 */
        public List m154474b1() {
            return this.f178093v;
        }

        /* JADX INFO: renamed from: c1 */
        public TypeParameter m154475c1(int i3) {
            return (TypeParameter) this.f178081j.get(i3);
        }

        /* JADX INFO: renamed from: d1 */
        public int m154476d1() {
            return this.f178081j.size();
        }

        /* JADX INFO: renamed from: e1 */
        public List m154477e1() {
            return this.f178081j;
        }

        /* JADX INFO: renamed from: f1 */
        public TypeTable m154478f1() {
            return this.f178071H;
        }

        /* JADX INFO: renamed from: g1 */
        public List m154479g1() {
            return this.f178072I;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178063N;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178075L;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178077f & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178078g) : 0;
            int iM155830p = 0;
            for (int i4 = 0; i4 < this.f178083l.size(); i4++) {
                iM155830p += CodedOutputStream.m155830p(((Integer) this.f178083l.get(i4)).intValue());
            }
            int iM155833s = iM155829o + iM155830p;
            if (!m154470X0().isEmpty()) {
                iM155833s = iM155833s + 1 + CodedOutputStream.m155830p(iM155830p);
            }
            this.f178084m = iM155830p;
            if ((this.f178077f & 2) == 2) {
                iM155833s += CodedOutputStream.m155829o(3, this.f178079h);
            }
            if ((this.f178077f & 4) == 4) {
                iM155833s += CodedOutputStream.m155829o(4, this.f178080i);
            }
            for (int i5 = 0; i5 < this.f178081j.size(); i5++) {
                iM155833s += CodedOutputStream.m155833s(5, (MessageLite) this.f178081j.get(i5));
            }
            for (int i6 = 0; i6 < this.f178082k.size(); i6++) {
                iM155833s += CodedOutputStream.m155833s(6, (MessageLite) this.f178082k.get(i6));
            }
            int iM155830p2 = 0;
            for (int i7 = 0; i7 < this.f178085n.size(); i7++) {
                iM155830p2 += CodedOutputStream.m155830p(((Integer) this.f178085n.get(i7)).intValue());
            }
            int iM155833s2 = iM155833s + iM155830p2;
            if (!m154463Q0().isEmpty()) {
                iM155833s2 = iM155833s2 + 1 + CodedOutputStream.m155830p(iM155830p2);
            }
            this.f178086o = iM155830p2;
            for (int i8 = 0; i8 < this.f178090s.size(); i8++) {
                iM155833s2 += CodedOutputStream.m155833s(8, (MessageLite) this.f178090s.get(i8));
            }
            for (int i9 = 0; i9 < this.f178091t.size(); i9++) {
                iM155833s2 += CodedOutputStream.m155833s(9, (MessageLite) this.f178091t.get(i9));
            }
            for (int i10 = 0; i10 < this.f178092u.size(); i10++) {
                iM155833s2 += CodedOutputStream.m155833s(10, (MessageLite) this.f178092u.get(i10));
            }
            for (int i11 = 0; i11 < this.f178093v.size(); i11++) {
                iM155833s2 += CodedOutputStream.m155833s(11, (MessageLite) this.f178093v.get(i11));
            }
            for (int i12 = 0; i12 < this.f178094w.size(); i12++) {
                iM155833s2 += CodedOutputStream.m155833s(13, (MessageLite) this.f178094w.get(i12));
            }
            int iM155830p3 = 0;
            for (int i13 = 0; i13 < this.f178095x.size(); i13++) {
                iM155830p3 += CodedOutputStream.m155830p(((Integer) this.f178095x.get(i13)).intValue());
            }
            int iM155833s3 = iM155833s2 + iM155830p3;
            if (!m154467U0().isEmpty()) {
                iM155833s3 = iM155833s3 + 2 + CodedOutputStream.m155830p(iM155830p3);
            }
            this.f178096y = iM155830p3;
            if ((this.f178077f & 8) == 8) {
                iM155833s3 += CodedOutputStream.m155829o(17, this.f178097z);
            }
            if ((this.f178077f & 16) == 16) {
                iM155833s3 += CodedOutputStream.m155833s(18, this.f178064A);
            }
            if ((this.f178077f & 32) == 32) {
                iM155833s3 += CodedOutputStream.m155829o(19, this.f178065B);
            }
            for (int i14 = 0; i14 < this.f178087p.size(); i14++) {
                iM155833s3 += CodedOutputStream.m155833s(20, (MessageLite) this.f178087p.get(i14));
            }
            int iM155830p4 = 0;
            for (int i15 = 0; i15 < this.f178088q.size(); i15++) {
                iM155830p4 += CodedOutputStream.m155830p(((Integer) this.f178088q.get(i15)).intValue());
            }
            int iM155830p5 = iM155833s3 + iM155830p4;
            if (!m154496u0().isEmpty()) {
                iM155830p5 = iM155830p5 + 2 + CodedOutputStream.m155830p(iM155830p4);
            }
            this.f178089r = iM155830p4;
            int iM155830p6 = 0;
            for (int i16 = 0; i16 < this.f178066C.size(); i16++) {
                iM155830p6 += CodedOutputStream.m155830p(((Integer) this.f178066C.get(i16)).intValue());
            }
            int iM155833s4 = iM155830p5 + iM155830p6;
            if (!m154457K0().isEmpty()) {
                iM155833s4 = iM155833s4 + 2 + CodedOutputStream.m155830p(iM155830p6);
            }
            this.f178067D = iM155830p6;
            for (int i17 = 0; i17 < this.f178068E.size(); i17++) {
                iM155833s4 += CodedOutputStream.m155833s(23, (MessageLite) this.f178068E.get(i17));
            }
            int iM155830p7 = 0;
            for (int i18 = 0; i18 < this.f178069F.size(); i18++) {
                iM155830p7 += CodedOutputStream.m155830p(((Integer) this.f178069F.get(i18)).intValue());
            }
            int iM155833s5 = iM155833s4 + iM155830p7;
            if (!m154461O0().isEmpty()) {
                iM155833s5 = iM155833s5 + 2 + CodedOutputStream.m155830p(iM155830p7);
            }
            this.f178070G = iM155830p7;
            if ((this.f178077f & 64) == 64) {
                iM155833s5 += CodedOutputStream.m155833s(30, this.f178071H);
            }
            int iM155830p8 = 0;
            for (int i19 = 0; i19 < this.f178072I.size(); i19++) {
                iM155830p8 += CodedOutputStream.m155830p(((Integer) this.f178072I.get(i19)).intValue());
            }
            int size = iM155833s5 + iM155830p8 + (m154479g1().size() * 2);
            if ((this.f178077f & 128) == 128) {
                size += CodedOutputStream.m155833s(32, this.f178073J);
            }
            int iM155931q = size + m155931q() + this.f178076d.size();
            this.f178075L = iM155931q;
            return iM155931q;
        }

        /* JADX INFO: renamed from: h1 */
        public VersionRequirementTable m154480h1() {
            return this.f178073J;
        }

        /* JADX INFO: renamed from: i1 */
        public boolean m154481i1() {
            return (this.f178077f & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178074K;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (!m154483k1()) {
                this.f178074K = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m154476d1(); i3++) {
                if (!m154475c1(i3).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            for (int i4 = 0; i4 < m154469W0(); i4++) {
                if (!m154468V0(i4).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            for (int i5 = 0; i5 < m154494t0(); i5++) {
                if (!m154493s0(i5).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            for (int i6 = 0; i6 < m154491q0(); i6++) {
                if (!m154489p0(i6).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            for (int i7 = 0; i7 < m154451E0(); i7++) {
                if (!m154450D0(i7).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            for (int i8 = 0; i8 < m154465S0(); i8++) {
                if (!m154464R0(i8).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            for (int i9 = 0; i9 < m154473a1(); i9++) {
                if (!m154472Z0(i9).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            for (int i10 = 0; i10 < m154501z0(); i10++) {
                if (!m154500y0(i10).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            if (m154485m1() && !m154454H0().isInitialized()) {
                this.f178074K = (byte) 0;
                return false;
            }
            for (int i11 = 0; i11 < m154459M0(); i11++) {
                if (!m154458L0(i11).isInitialized()) {
                    this.f178074K = (byte) 0;
                    return false;
                }
            }
            if (m154488o1() && !m154478f1().isInitialized()) {
                this.f178074K = (byte) 0;
                return false;
            }
            if (m155930p()) {
                this.f178074K = (byte) 1;
                return true;
            }
            this.f178074K = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: j1 */
        public boolean m154482j1() {
            return (this.f178077f & 1) == 1;
        }

        /* JADX INFO: renamed from: k1 */
        public boolean m154483k1() {
            return (this.f178077f & 2) == 2;
        }

        /* JADX INFO: renamed from: l1 */
        public boolean m154484l1() {
            return (this.f178077f & 8) == 8;
        }

        /* JADX INFO: renamed from: m1 */
        public boolean m154485m1() {
            return (this.f178077f & 16) == 16;
        }

        /* JADX INFO: renamed from: n1 */
        public boolean m154486n1() {
            return (this.f178077f & 32) == 32;
        }

        /* JADX INFO: renamed from: o0 */
        public int m154487o0() {
            return this.f178080i;
        }

        /* JADX INFO: renamed from: o1 */
        public boolean m154488o1() {
            return (this.f178077f & 64) == 64;
        }

        /* JADX INFO: renamed from: p0 */
        public Constructor m154489p0(int i3) {
            return (Constructor) this.f178090s.get(i3);
        }

        /* JADX INFO: renamed from: p1 */
        public boolean m154490p1() {
            return (this.f178077f & 128) == 128;
        }

        /* JADX INFO: renamed from: q0 */
        public int m154491q0() {
            return this.f178090s.size();
        }

        /* JADX INFO: renamed from: r0 */
        public List m154492r0() {
            return this.f178090s;
        }

        /* JADX INFO: renamed from: s0 */
        public Type m154493s0(int i3) {
            return (Type) this.f178087p.get(i3);
        }

        /* JADX INFO: renamed from: t0 */
        public int m154494t0() {
            return this.f178087p.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154440r1();
        }

        /* JADX INFO: renamed from: u0 */
        public List m154496u0() {
            return this.f178088q;
        }

        /* JADX INFO: renamed from: v0 */
        public List m154497v0() {
            return this.f178087p;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154441s1(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
        public Class getDefaultInstanceForType() {
            return f178062M;
        }

        /* JADX INFO: renamed from: y0 */
        public EnumEntry m154500y0(int i3) {
            return (EnumEntry) this.f178094w.get(i3);
        }

        /* JADX INFO: renamed from: z0 */
        public int m154501z0() {
            return this.f178094w.size();
        }
    }

    public interface ClassOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<Constructor> implements ConstructorOrBuilder {

        /* JADX INFO: renamed from: l */
        private static final Constructor f178133l;

        /* JADX INFO: renamed from: m */
        public static Parser f178134m = new AbstractParser<Constructor>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Constructor mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Constructor(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178135d;

        /* JADX INFO: renamed from: f */
        private int f178136f;

        /* JADX INFO: renamed from: g */
        private int f178137g;

        /* JADX INFO: renamed from: h */
        private List f178138h;

        /* JADX INFO: renamed from: i */
        private List f178139i;

        /* JADX INFO: renamed from: j */
        private byte f178140j;

        /* JADX INFO: renamed from: k */
        private int f178141k;

        /* JADX INFO: loaded from: classes4.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Constructor, Builder> implements ConstructorOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178142f;

            /* JADX INFO: renamed from: g */
            private int f178143g = 6;

            /* JADX INFO: renamed from: h */
            private List f178144h = Collections.emptyList();

            /* JADX INFO: renamed from: i */
            private List f178145i = Collections.emptyList();

            private Builder() {
                m154563x();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m154560u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m154561v() {
                if ((this.f178142f & 2) != 2) {
                    this.f178144h = new ArrayList(this.f178144h);
                    this.f178142f |= 2;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m154562w() {
                if ((this.f178142f & 4) != 4) {
                    this.f178145i = new ArrayList(this.f178145i);
                    this.f178142f |= 4;
                }
            }

            /* JADX INFO: renamed from: x */
            private void m154563x() {
            }

            /* JADX INFO: renamed from: A */
            public Builder m154564A(int i3) {
                this.f178142f |= 1;
                this.f178143g = i3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Constructor build() {
                Constructor constructorM154566s = m154566s();
                if (constructorM154566s.isInitialized()) {
                    return constructorM154566s;
                }
                throw AbstractMessageLite.Builder.m155717d(constructorM154566s);
            }

            /* JADX INFO: renamed from: s */
            public Constructor m154566s() {
                Constructor constructor = new Constructor(this);
                int i3 = (this.f178142f & 1) != 1 ? 0 : 1;
                constructor.f178137g = this.f178143g;
                if ((this.f178142f & 2) == 2) {
                    this.f178144h = Collections.unmodifiableList(this.f178144h);
                    this.f178142f &= -3;
                }
                constructor.f178138h = this.f178144h;
                if ((this.f178142f & 4) == 4) {
                    this.f178145i = Collections.unmodifiableList(this.f178145i);
                    this.f178142f &= -5;
                }
                constructor.f178139i = this.f178145i;
                constructor.f178136f = i3;
                return constructor;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154560u().mo154316h(m154566s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Constructor constructor) {
                if (constructor == Constructor.m154542E()) {
                    return this;
                }
                if (constructor.m154555L()) {
                    m154564A(constructor.m154550G());
                }
                if (!constructor.f178138h.isEmpty()) {
                    if (this.f178144h.isEmpty()) {
                        this.f178144h = constructor.f178138h;
                        this.f178142f &= -3;
                    } else {
                        m154561v();
                        this.f178144h.addAll(constructor.f178138h);
                    }
                }
                if (!constructor.f178139i.isEmpty()) {
                    if (this.f178145i.isEmpty()) {
                        this.f178145i = constructor.f178139i;
                        this.f178142f &= -5;
                    } else {
                        m154562w();
                        this.f178145i.addAll(constructor.f178139i);
                    }
                }
                m155927p(constructor);
                m155923i(m155922f().m155741b(constructor.f178135d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Constructor constructor = null;
                try {
                    try {
                        Constructor constructor2 = (Constructor) Constructor.f178134m.mo154293d(codedInputStream, extensionRegistryLite);
                        if (constructor2 != null) {
                            mo154316h(constructor2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Constructor constructor3 = (Constructor) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            constructor = constructor3;
                            if (constructor != null) {
                                mo154316h(constructor);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (constructor != null) {
                        mo154316h(constructor);
                    }
                    throw th;
                }
            }
        }

        static {
            Constructor constructor = new Constructor(true);
            f178133l = constructor;
            constructor.m154543M();
        }

        private Constructor(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178140j = (byte) -1;
            this.f178141k = -1;
            m154543M();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                try {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 8) {
                                    this.f178136f |= 1;
                                    this.f178137g = codedInputStream.m155798s();
                                } else if (iM155779K == 18) {
                                    if ((i3 & 2) != 2) {
                                        this.f178138h = new ArrayList();
                                        i3 |= 2;
                                    }
                                    this.f178138h.add(codedInputStream.m155800u(ValueParameter.f178488p, extensionRegistryLite));
                                } else if (iM155779K == 248) {
                                    if ((i3 & 4) != 4) {
                                        this.f178139i = new ArrayList();
                                        i3 |= 4;
                                    }
                                    this.f178139i.add(Integer.valueOf(codedInputStream.m155798s()));
                                } else if (iM155779K == 250) {
                                    int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                    if ((i3 & 4) != 4 && codedInputStream.m155786e() > 0) {
                                        this.f178139i = new ArrayList();
                                        i3 |= 4;
                                    }
                                    while (codedInputStream.m155786e() > 0) {
                                        this.f178139i.add(Integer.valueOf(codedInputStream.m155798s()));
                                    }
                                    codedInputStream.m155788i(iM155789j);
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.m155958j(this);
                        }
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if ((i3 & 2) == 2) {
                        this.f178138h = Collections.unmodifiableList(this.f178138h);
                    }
                    if ((i3 & 4) == 4) {
                        this.f178139i = Collections.unmodifiableList(this.f178139i);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178135d = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if ((i3 & 2) == 2) {
                this.f178138h = Collections.unmodifiableList(this.f178138h);
            }
            if ((i3 & 4) == 4) {
                this.f178139i = Collections.unmodifiableList(this.f178139i);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178135d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Constructor(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178140j = (byte) -1;
            this.f178141k = -1;
            this.f178135d = extendableBuilder.m155922f();
        }

        private Constructor(boolean z2) {
            this.f178140j = (byte) -1;
            this.f178141k = -1;
            this.f178135d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: E */
        public static Constructor m154542E() {
            return f178133l;
        }

        /* JADX INFO: renamed from: M */
        private void m154543M() {
            this.f178137g = 6;
            this.f178138h = Collections.emptyList();
            this.f178139i = Collections.emptyList();
        }

        /* JADX INFO: renamed from: N */
        public static Builder m154544N() {
            return Builder.m154560u();
        }

        /* JADX INFO: renamed from: O */
        public static Builder m154545O(Constructor constructor) {
            return m154544N().mo154316h(constructor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public Constructor getDefaultInstanceForType() {
            return f178133l;
        }

        /* JADX INFO: renamed from: G */
        public int m154550G() {
            return this.f178137g;
        }

        /* JADX INFO: renamed from: H */
        public ValueParameter m154551H(int i3) {
            return (ValueParameter) this.f178138h.get(i3);
        }

        /* JADX INFO: renamed from: I */
        public int m154552I() {
            return this.f178138h.size();
        }

        /* JADX INFO: renamed from: J */
        public List m154553J() {
            return this.f178138h;
        }

        /* JADX INFO: renamed from: K */
        public List m154554K() {
            return this.f178139i;
        }

        /* JADX INFO: renamed from: L */
        public boolean m154555L() {
            return (this.f178136f & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154544N();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154545O(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178136f & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178137g);
            }
            for (int i3 = 0; i3 < this.f178138h.size(); i3++) {
                codedOutputStream.m155860d0(2, (MessageLite) this.f178138h.get(i3));
            }
            for (int i4 = 0; i4 < this.f178139i.size(); i4++) {
                codedOutputStream.m155857a0(31, ((Integer) this.f178139i.get(i4)).intValue());
            }
            extensionWriterM155936v.m155937a(19000, codedOutputStream);
            codedOutputStream.m155865i0(this.f178135d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178134m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178141k;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178136f & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178137g) : 0;
            for (int i4 = 0; i4 < this.f178138h.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(2, (MessageLite) this.f178138h.get(i4));
            }
            int iM155830p = 0;
            for (int i5 = 0; i5 < this.f178139i.size(); i5++) {
                iM155830p += CodedOutputStream.m155830p(((Integer) this.f178139i.get(i5)).intValue());
            }
            int size = iM155829o + iM155830p + (m154554K().size() * 2) + m155931q() + this.f178135d.size();
            this.f178141k = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178140j;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            for (int i3 = 0; i3 < m154552I(); i3++) {
                if (!m154551H(i3).isInitialized()) {
                    this.f178140j = (byte) 0;
                    return false;
                }
            }
            if (m155930p()) {
                this.f178140j = (byte) 1;
                return true;
            }
            this.f178140j = (byte) 0;
            return false;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface ConstructorOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Contract extends GeneratedMessageLite implements ContractOrBuilder {

        /* JADX INFO: renamed from: h */
        private static final Contract f178146h;

        /* JADX INFO: renamed from: i */
        public static Parser f178147i = new AbstractParser<Contract>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Contract mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Contract(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178148c;

        /* JADX INFO: renamed from: d */
        private List f178149d;

        /* JADX INFO: renamed from: f */
        private byte f178150f;

        /* JADX INFO: renamed from: g */
        private int f178151g;

        /* JADX INFO: loaded from: classes12.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Contract, Builder> implements ContractOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178152c;

            /* JADX INFO: renamed from: d */
            private List f178153d = Collections.emptyList();

            private Builder() {
                m154585r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m154583p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m154584q() {
                if ((this.f178152c & 1) != 1) {
                    this.f178153d = new ArrayList(this.f178153d);
                    this.f178152c |= 1;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m154585r() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Contract build() {
                Contract contractM154587n = m154587n();
                if (contractM154587n.isInitialized()) {
                    return contractM154587n;
                }
                throw AbstractMessageLite.Builder.m155717d(contractM154587n);
            }

            /* JADX INFO: renamed from: n */
            public Contract m154587n() {
                Contract contract = new Contract(this);
                if ((this.f178152c & 1) == 1) {
                    this.f178153d = Collections.unmodifiableList(this.f178153d);
                    this.f178152c &= -2;
                }
                contract.f178149d = this.f178153d;
                return contract;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154583p().mo154316h(m154587n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Contract contract) {
                if (contract == Contract.m154573r()) {
                    return this;
                }
                if (!contract.f178149d.isEmpty()) {
                    if (this.f178153d.isEmpty()) {
                        this.f178153d = contract.f178149d;
                        this.f178152c &= -2;
                    } else {
                        m154584q();
                        this.f178153d.addAll(contract.f178149d);
                    }
                }
                m155923i(m155922f().m155741b(contract.f178148c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Contract contract = null;
                try {
                    try {
                        Contract contract2 = (Contract) Contract.f178147i.mo154293d(codedInputStream, extensionRegistryLite);
                        if (contract2 != null) {
                            mo154316h(contract2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Contract contract3 = (Contract) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            contract = contract3;
                            if (contract != null) {
                                mo154316h(contract);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (contract != null) {
                        mo154316h(contract);
                    }
                    throw th;
                }
            }
        }

        static {
            Contract contract = new Contract(true);
            f178146h = contract;
            contract.m154574u();
        }

        private Contract(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178150f = (byte) -1;
            this.f178151g = -1;
            m154574u();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 10) {
                                    if (!z3) {
                                        this.f178149d = new ArrayList();
                                        z3 = true;
                                    }
                                    this.f178149d.add(codedInputStream.m155800u(Effect.f178155m, extensionRegistryLite));
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.m155958j(this);
                        }
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if (z3) {
                        this.f178149d = Collections.unmodifiableList(this.f178149d);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178148c = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if (z3) {
                this.f178149d = Collections.unmodifiableList(this.f178149d);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178148c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Contract(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178150f = (byte) -1;
            this.f178151g = -1;
            this.f178148c = builder.m155922f();
        }

        private Contract(boolean z2) {
            this.f178150f = (byte) -1;
            this.f178151g = -1;
            this.f178148c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: r */
        public static Contract m154573r() {
            return f178146h;
        }

        /* JADX INFO: renamed from: u */
        private void m154574u() {
            this.f178149d = Collections.emptyList();
        }

        /* JADX INFO: renamed from: v */
        public static Builder m154575v() {
            return Builder.m154583p();
        }

        /* JADX INFO: renamed from: w */
        public static Builder m154576w(Contract contract) {
            return m154575v().mo154316h(contract);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i3 = 0; i3 < this.f178149d.size(); i3++) {
                codedOutputStream.m155860d0(1, (MessageLite) this.f178149d.get(i3));
            }
            codedOutputStream.m155865i0(this.f178148c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178147i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178151g;
            if (i3 != -1) {
                return i3;
            }
            int iM155833s = 0;
            for (int i4 = 0; i4 < this.f178149d.size(); i4++) {
                iM155833s += CodedOutputStream.m155833s(1, (MessageLite) this.f178149d.get(i4));
            }
            int size = iM155833s + this.f178148c.size();
            this.f178151g = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178150f;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            for (int i3 = 0; i3 < m154578t(); i3++) {
                if (!m154577s(i3).isInitialized()) {
                    this.f178150f = (byte) 0;
                    return false;
                }
            }
            this.f178150f = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: s */
        public Effect m154577s(int i3) {
            return (Effect) this.f178149d.get(i3);
        }

        /* JADX INFO: renamed from: t */
        public int m154578t() {
            return this.f178149d.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154575v();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154576w(this);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface ContractOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Effect extends GeneratedMessageLite implements EffectOrBuilder {

        /* JADX INFO: renamed from: l */
        private static final Effect f178154l;

        /* JADX INFO: renamed from: m */
        public static Parser f178155m = new AbstractParser<Effect>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Effect mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Effect(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178156c;

        /* JADX INFO: renamed from: d */
        private int f178157d;

        /* JADX INFO: renamed from: f */
        private EffectType f178158f;

        /* JADX INFO: renamed from: g */
        private List f178159g;

        /* JADX INFO: renamed from: h */
        private Expression f178160h;

        /* JADX INFO: renamed from: i */
        private InvocationKind f178161i;

        /* JADX INFO: renamed from: j */
        private byte f178162j;

        /* JADX INFO: renamed from: k */
        private int f178163k;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Effect, Builder> implements EffectOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178164c;

            /* JADX INFO: renamed from: d */
            private EffectType f178165d = EffectType.RETURNS_CONSTANT;

            /* JADX INFO: renamed from: f */
            private List f178166f = Collections.emptyList();

            /* JADX INFO: renamed from: g */
            private Expression f178167g = Expression.m154651C();

            /* JADX INFO: renamed from: h */
            private InvocationKind f178168h = InvocationKind.AT_MOST_ONCE;

            private Builder() {
                m154616r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m154614p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m154615q() {
                if ((this.f178164c & 2) != 2) {
                    this.f178166f = new ArrayList(this.f178166f);
                    this.f178164c |= 2;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m154616r() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Effect build() {
                Effect effectM154618n = m154618n();
                if (effectM154618n.isInitialized()) {
                    return effectM154618n;
                }
                throw AbstractMessageLite.Builder.m155717d(effectM154618n);
            }

            /* JADX INFO: renamed from: n */
            public Effect m154618n() {
                Effect effect = new Effect(this);
                int i3 = this.f178164c;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                effect.f178158f = this.f178165d;
                if ((this.f178164c & 2) == 2) {
                    this.f178166f = Collections.unmodifiableList(this.f178166f);
                    this.f178164c &= -3;
                }
                effect.f178159g = this.f178166f;
                if ((i3 & 4) == 4) {
                    i4 |= 2;
                }
                effect.f178160h = this.f178167g;
                if ((i3 & 8) == 8) {
                    i4 |= 4;
                }
                effect.f178161i = this.f178168h;
                effect.f178157d = i4;
                return effect;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154614p().mo154316h(m154618n());
            }

            /* JADX INFO: renamed from: s */
            public Builder m154620s(Expression expression) {
                if ((this.f178164c & 4) != 4 || this.f178167g == Expression.m154651C()) {
                    this.f178167g = expression;
                } else {
                    this.f178167g = Expression.m154654Q(this.f178167g).mo154316h(expression).m154689n();
                }
                this.f178164c |= 4;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Effect effect) {
                if (effect == Effect.m154601w()) {
                    return this;
                }
                if (effect.m154604C()) {
                    m154623v(effect.m154611z());
                }
                if (!effect.f178159g.isEmpty()) {
                    if (this.f178166f.isEmpty()) {
                        this.f178166f = effect.f178159g;
                        this.f178164c &= -3;
                    } else {
                        m154615q();
                        this.f178166f.addAll(effect.f178159g);
                    }
                }
                if (effect.m154603B()) {
                    m154620s(effect.m154608v());
                }
                if (effect.m154605D()) {
                    m154624w(effect.m154602A());
                }
                m155923i(m155922f().m155741b(effect.f178156c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Effect effect = null;
                try {
                    try {
                        Effect effect2 = (Effect) Effect.f178155m.mo154293d(codedInputStream, extensionRegistryLite);
                        if (effect2 != null) {
                            mo154316h(effect2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Effect effect3 = (Effect) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            effect = effect3;
                            if (effect != null) {
                                mo154316h(effect);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (effect != null) {
                        mo154316h(effect);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public Builder m154623v(EffectType effectType) {
                effectType.getClass();
                this.f178164c |= 1;
                this.f178165d = effectType;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public Builder m154624w(InvocationKind invocationKind) {
                invocationKind.getClass();
                this.f178164c |= 8;
                this.f178168h = invocationKind;
                return this;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        public enum EffectType implements Internal.EnumLite {
            RETURNS_CONSTANT(0, 0),
            CALLS(1, 1),
            RETURNS_NOT_NULL(2, 2);


            /* JADX INFO: renamed from: g */
            private static Internal.EnumLiteMap f178172g = new Internal.EnumLiteMap<EffectType>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.EffectType.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public EffectType findValueByNumber(int i3) {
                    return EffectType.m154625a(i3);
                }
            };

            /* JADX INFO: renamed from: b */
            private final int f178174b;

            EffectType(int i3, int i4) {
                this.f178174b = i4;
            }

            /* JADX INFO: renamed from: a */
            public static EffectType m154625a(int i3) {
                if (i3 == 0) {
                    return RETURNS_CONSTANT;
                }
                if (i3 == 1) {
                    return CALLS;
                }
                if (i3 != 2) {
                    return null;
                }
                return RETURNS_NOT_NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f178174b;
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        public enum InvocationKind implements Internal.EnumLite {
            AT_MOST_ONCE(0, 0),
            EXACTLY_ONCE(1, 1),
            AT_LEAST_ONCE(2, 2);


            /* JADX INFO: renamed from: g */
            private static Internal.EnumLiteMap f178178g = new Internal.EnumLiteMap<InvocationKind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.InvocationKind.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public InvocationKind findValueByNumber(int i3) {
                    return InvocationKind.m154627a(i3);
                }
            };

            /* JADX INFO: renamed from: b */
            private final int f178180b;

            InvocationKind(int i3, int i4) {
                this.f178180b = i4;
            }

            /* JADX INFO: renamed from: a */
            public static InvocationKind m154627a(int i3) {
                if (i3 == 0) {
                    return AT_MOST_ONCE;
                }
                if (i3 == 1) {
                    return EXACTLY_ONCE;
                }
                if (i3 != 2) {
                    return null;
                }
                return AT_LEAST_ONCE;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f178180b;
            }
        }

        static {
            Effect effect = new Effect(true);
            f178154l = effect;
            effect.m154591E();
        }

        private Effect(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178162j = (byte) -1;
            this.f178163k = -1;
            m154591E();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            char c3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 8) {
                                int iM155793n = codedInputStream.m155793n();
                                EffectType effectTypeM154625a = EffectType.m154625a(iM155793n);
                                if (effectTypeM154625a == null) {
                                    codedOutputStreamM155813J.m155871o0(iM155779K);
                                    codedOutputStreamM155813J.m155871o0(iM155793n);
                                } else {
                                    this.f178157d |= 1;
                                    this.f178158f = effectTypeM154625a;
                                }
                            } else if (iM155779K == 18) {
                                if ((c3 & 2) != 2) {
                                    this.f178159g = new ArrayList();
                                    c3 = 2;
                                }
                                this.f178159g.add(codedInputStream.m155800u(Expression.f178191p, extensionRegistryLite));
                            } else if (iM155779K == 26) {
                                Expression.Builder builder = (this.f178157d & 2) == 2 ? this.f178160h.toBuilder() : null;
                                Expression expression = (Expression) codedInputStream.m155800u(Expression.f178191p, extensionRegistryLite);
                                this.f178160h = expression;
                                if (builder != null) {
                                    builder.mo154316h(expression);
                                    this.f178160h = builder.m154689n();
                                }
                                this.f178157d |= 2;
                            } else if (iM155779K == 32) {
                                int iM155793n2 = codedInputStream.m155793n();
                                InvocationKind invocationKindM154627a = InvocationKind.m154627a(iM155793n2);
                                if (invocationKindM154627a == null) {
                                    codedOutputStreamM155813J.m155871o0(iM155779K);
                                    codedOutputStreamM155813J.m155871o0(iM155793n2);
                                } else {
                                    this.f178157d |= 4;
                                    this.f178161i = invocationKindM154627a;
                                }
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        if ((c3 & 2) == 2) {
                            this.f178159g = Collections.unmodifiableList(this.f178159g);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178156c = outputM155739p.m155758e();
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
            if ((c3 & 2) == 2) {
                this.f178159g = Collections.unmodifiableList(this.f178159g);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178156c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Effect(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178162j = (byte) -1;
            this.f178163k = -1;
            this.f178156c = builder.m155922f();
        }

        private Effect(boolean z2) {
            this.f178162j = (byte) -1;
            this.f178163k = -1;
            this.f178156c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: E */
        private void m154591E() {
            this.f178158f = EffectType.RETURNS_CONSTANT;
            this.f178159g = Collections.emptyList();
            this.f178160h = Expression.m154651C();
            this.f178161i = InvocationKind.AT_MOST_ONCE;
        }

        /* JADX INFO: renamed from: F */
        public static Builder m154592F() {
            return Builder.m154614p();
        }

        /* JADX INFO: renamed from: G */
        public static Builder m154593G(Effect effect) {
            return m154592F().mo154316h(effect);
        }

        /* JADX INFO: renamed from: w */
        public static Effect m154601w() {
            return f178154l;
        }

        /* JADX INFO: renamed from: A */
        public InvocationKind m154602A() {
            return this.f178161i;
        }

        /* JADX INFO: renamed from: B */
        public boolean m154603B() {
            return (this.f178157d & 2) == 2;
        }

        /* JADX INFO: renamed from: C */
        public boolean m154604C() {
            return (this.f178157d & 1) == 1;
        }

        /* JADX INFO: renamed from: D */
        public boolean m154605D() {
            return (this.f178157d & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154592F();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154593G(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f178157d & 1) == 1) {
                codedOutputStream.m155849S(1, this.f178158f.getNumber());
            }
            for (int i3 = 0; i3 < this.f178159g.size(); i3++) {
                codedOutputStream.m155860d0(2, (MessageLite) this.f178159g.get(i3));
            }
            if ((this.f178157d & 2) == 2) {
                codedOutputStream.m155860d0(3, this.f178160h);
            }
            if ((this.f178157d & 4) == 4) {
                codedOutputStream.m155849S(4, this.f178161i.getNumber());
            }
            codedOutputStream.m155865i0(this.f178156c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178155m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178163k;
            if (i3 != -1) {
                return i3;
            }
            int iM155822h = (this.f178157d & 1) == 1 ? CodedOutputStream.m155822h(1, this.f178158f.getNumber()) : 0;
            for (int i4 = 0; i4 < this.f178159g.size(); i4++) {
                iM155822h += CodedOutputStream.m155833s(2, (MessageLite) this.f178159g.get(i4));
            }
            if ((this.f178157d & 2) == 2) {
                iM155822h += CodedOutputStream.m155833s(3, this.f178160h);
            }
            if ((this.f178157d & 4) == 4) {
                iM155822h += CodedOutputStream.m155822h(4, this.f178161i.getNumber());
            }
            int size = iM155822h + this.f178156c.size();
            this.f178163k = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178162j;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            for (int i3 = 0; i3 < m154610y(); i3++) {
                if (!m154609x(i3).isInitialized()) {
                    this.f178162j = (byte) 0;
                    return false;
                }
            }
            if (!m154603B() || m154608v().isInitialized()) {
                this.f178162j = (byte) 1;
                return true;
            }
            this.f178162j = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: v */
        public Expression m154608v() {
            return this.f178160h;
        }

        /* JADX INFO: renamed from: x */
        public Expression m154609x(int i3) {
            return (Expression) this.f178159g.get(i3);
        }

        /* JADX INFO: renamed from: y */
        public int m154610y() {
            return this.f178159g.size();
        }

        /* JADX INFO: renamed from: z */
        public EffectType m154611z() {
            return this.f178158f;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface EffectOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<EnumEntry> implements EnumEntryOrBuilder {

        /* JADX INFO: renamed from: j */
        private static final EnumEntry f178181j;

        /* JADX INFO: renamed from: k */
        public static Parser f178182k = new AbstractParser<EnumEntry>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public EnumEntry mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new EnumEntry(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178183d;

        /* JADX INFO: renamed from: f */
        private int f178184f;

        /* JADX INFO: renamed from: g */
        private int f178185g;

        /* JADX INFO: renamed from: h */
        private byte f178186h;

        /* JADX INFO: renamed from: i */
        private int f178187i;

        /* JADX INFO: loaded from: classes5.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<EnumEntry, Builder> implements EnumEntryOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178188f;

            /* JADX INFO: renamed from: g */
            private int f178189g;

            private Builder() {
                m154644v();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m154643u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m154644v() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public EnumEntry build() {
                EnumEntry enumEntryM154646s = m154646s();
                if (enumEntryM154646s.isInitialized()) {
                    return enumEntryM154646s;
                }
                throw AbstractMessageLite.Builder.m155717d(enumEntryM154646s);
            }

            /* JADX INFO: renamed from: s */
            public EnumEntry m154646s() {
                EnumEntry enumEntry = new EnumEntry(this);
                int i3 = (this.f178188f & 1) != 1 ? 0 : 1;
                enumEntry.f178185g = this.f178189g;
                enumEntry.f178184f = i3;
                return enumEntry;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154643u().mo154316h(m154646s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(EnumEntry enumEntry) {
                if (enumEntry == EnumEntry.m154629A()) {
                    return this;
                }
                if (enumEntry.m154638D()) {
                    m154650y(enumEntry.m154637C());
                }
                m155927p(enumEntry);
                m155923i(m155922f().m155741b(enumEntry.f178183d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                EnumEntry enumEntry = null;
                try {
                    try {
                        EnumEntry enumEntry2 = (EnumEntry) EnumEntry.f178182k.mo154293d(codedInputStream, extensionRegistryLite);
                        if (enumEntry2 != null) {
                            mo154316h(enumEntry2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        EnumEntry enumEntry3 = (EnumEntry) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            enumEntry = enumEntry3;
                            if (enumEntry != null) {
                                mo154316h(enumEntry);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (enumEntry != null) {
                        mo154316h(enumEntry);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: y */
            public Builder m154650y(int i3) {
                this.f178188f |= 1;
                this.f178189g = i3;
                return this;
            }
        }

        static {
            EnumEntry enumEntry = new EnumEntry(true);
            f178181j = enumEntry;
            enumEntry.m154630E();
        }

        private EnumEntry(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178186h = (byte) -1;
            this.f178187i = -1;
            m154630E();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 8) {
                                    this.f178184f |= 1;
                                    this.f178185g = codedInputStream.m155798s();
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.m155958j(this);
                        }
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178183d = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178183d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private EnumEntry(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178186h = (byte) -1;
            this.f178187i = -1;
            this.f178183d = extendableBuilder.m155922f();
        }

        private EnumEntry(boolean z2) {
            this.f178186h = (byte) -1;
            this.f178187i = -1;
            this.f178183d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: A */
        public static EnumEntry m154629A() {
            return f178181j;
        }

        /* JADX INFO: renamed from: E */
        private void m154630E() {
            this.f178185g = 0;
        }

        /* JADX INFO: renamed from: F */
        public static Builder m154631F() {
            return Builder.m154643u();
        }

        /* JADX INFO: renamed from: G */
        public static Builder m154632G(EnumEntry enumEntry) {
            return m154631F().mo154316h(enumEntry);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public EnumEntry getDefaultInstanceForType() {
            return f178181j;
        }

        /* JADX INFO: renamed from: C */
        public int m154637C() {
            return this.f178185g;
        }

        /* JADX INFO: renamed from: D */
        public boolean m154638D() {
            return (this.f178184f & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154631F();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154632G(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178184f & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178185g);
            }
            extensionWriterM155936v.m155937a(200, codedOutputStream);
            codedOutputStream.m155865i0(this.f178183d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178182k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178187i;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = ((this.f178184f & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178185g) : 0) + m155931q() + this.f178183d.size();
            this.f178187i = iM155829o;
            return iM155829o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178186h;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (m155930p()) {
                this.f178186h = (byte) 1;
                return true;
            }
            this.f178186h = (byte) 0;
            return false;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface EnumEntryOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Expression extends GeneratedMessageLite implements ExpressionOrBuilder {

        /* JADX INFO: renamed from: o */
        private static final Expression f178190o;

        /* JADX INFO: renamed from: p */
        public static Parser f178191p = new AbstractParser<Expression>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Expression mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Expression(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178192c;

        /* JADX INFO: renamed from: d */
        private int f178193d;

        /* JADX INFO: renamed from: f */
        private int f178194f;

        /* JADX INFO: renamed from: g */
        private int f178195g;

        /* JADX INFO: renamed from: h */
        private ConstantValue f178196h;

        /* JADX INFO: renamed from: i */
        private Type f178197i;

        /* JADX INFO: renamed from: j */
        private int f178198j;

        /* JADX INFO: renamed from: k */
        private List f178199k;

        /* JADX INFO: renamed from: l */
        private List f178200l;

        /* JADX INFO: renamed from: m */
        private byte f178201m;

        /* JADX INFO: renamed from: n */
        private int f178202n;

        /* JADX INFO: loaded from: classes12.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Expression, Builder> implements ExpressionOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178203c;

            /* JADX INFO: renamed from: d */
            private int f178204d;

            /* JADX INFO: renamed from: f */
            private int f178205f;

            /* JADX INFO: renamed from: i */
            private int f178208i;

            /* JADX INFO: renamed from: g */
            private ConstantValue f178206g = ConstantValue.TRUE;

            /* JADX INFO: renamed from: h */
            private Type f178207h = Type.m155032U();

            /* JADX INFO: renamed from: j */
            private List f178209j = Collections.emptyList();

            /* JADX INFO: renamed from: k */
            private List f178210k = Collections.emptyList();

            private Builder() {
                m154687s();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m154684p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m154685q() {
                if ((this.f178203c & 32) != 32) {
                    this.f178209j = new ArrayList(this.f178209j);
                    this.f178203c |= 32;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m154686r() {
                if ((this.f178203c & 64) != 64) {
                    this.f178210k = new ArrayList(this.f178210k);
                    this.f178203c |= 64;
                }
            }

            /* JADX INFO: renamed from: s */
            private void m154687s() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Expression build() {
                Expression expressionM154689n = m154689n();
                if (expressionM154689n.isInitialized()) {
                    return expressionM154689n;
                }
                throw AbstractMessageLite.Builder.m155717d(expressionM154689n);
            }

            /* JADX INFO: renamed from: n */
            public Expression m154689n() {
                Expression expression = new Expression(this);
                int i3 = this.f178203c;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                expression.f178194f = this.f178204d;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                expression.f178195g = this.f178205f;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                expression.f178196h = this.f178206g;
                if ((i3 & 8) == 8) {
                    i4 |= 8;
                }
                expression.f178197i = this.f178207h;
                if ((i3 & 16) == 16) {
                    i4 |= 16;
                }
                expression.f178198j = this.f178208i;
                if ((this.f178203c & 32) == 32) {
                    this.f178209j = Collections.unmodifiableList(this.f178209j);
                    this.f178203c &= -33;
                }
                expression.f178199k = this.f178209j;
                if ((this.f178203c & 64) == 64) {
                    this.f178210k = Collections.unmodifiableList(this.f178210k);
                    this.f178203c &= -65;
                }
                expression.f178200l = this.f178210k;
                expression.f178193d = i4;
                return expression;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154684p().mo154316h(m154689n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Expression expression) {
                if (expression == Expression.m154651C()) {
                    return this;
                }
                if (expression.m154675K()) {
                    m154695x(expression.m154668D());
                }
                if (expression.m154678N()) {
                    m154697z(expression.m154673I());
                }
                if (expression.m154674J()) {
                    m154694w(expression.m154667B());
                }
                if (expression.m154676L()) {
                    m154693v(expression.m154669E());
                }
                if (expression.m154677M()) {
                    m154696y(expression.m154670F());
                }
                if (!expression.f178199k.isEmpty()) {
                    if (this.f178209j.isEmpty()) {
                        this.f178209j = expression.f178199k;
                        this.f178203c &= -33;
                    } else {
                        m154685q();
                        this.f178209j.addAll(expression.f178199k);
                    }
                }
                if (!expression.f178200l.isEmpty()) {
                    if (this.f178210k.isEmpty()) {
                        this.f178210k = expression.f178200l;
                        this.f178203c &= -65;
                    } else {
                        m154686r();
                        this.f178210k.addAll(expression.f178200l);
                    }
                }
                m155923i(m155922f().m155741b(expression.f178192c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Expression expression = null;
                try {
                    try {
                        Expression expression2 = (Expression) Expression.f178191p.mo154293d(codedInputStream, extensionRegistryLite);
                        if (expression2 != null) {
                            mo154316h(expression2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Expression expression3 = (Expression) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            expression = expression3;
                            if (expression != null) {
                                mo154316h(expression);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (expression != null) {
                        mo154316h(expression);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public Builder m154693v(Type type) {
                if ((this.f178203c & 8) != 8 || this.f178207h == Type.m155032U()) {
                    this.f178207h = type;
                } else {
                    this.f178207h = Type.m155035w0(this.f178207h).mo154316h(type).m155120s();
                }
                this.f178203c |= 8;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public Builder m154694w(ConstantValue constantValue) {
                constantValue.getClass();
                this.f178203c |= 4;
                this.f178206g = constantValue;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public Builder m154695x(int i3) {
                this.f178203c |= 1;
                this.f178204d = i3;
                return this;
            }

            /* JADX INFO: renamed from: y */
            public Builder m154696y(int i3) {
                this.f178203c |= 16;
                this.f178208i = i3;
                return this;
            }

            /* JADX INFO: renamed from: z */
            public Builder m154697z(int i3) {
                this.f178203c |= 2;
                this.f178205f = i3;
                return this;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        public enum ConstantValue implements Internal.EnumLite {
            TRUE(0, 0),
            FALSE(1, 1),
            NULL(2, 2);


            /* JADX INFO: renamed from: g */
            private static Internal.EnumLiteMap f178214g = new Internal.EnumLiteMap<ConstantValue>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.ConstantValue.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public ConstantValue findValueByNumber(int i3) {
                    return ConstantValue.m154698a(i3);
                }
            };

            /* JADX INFO: renamed from: b */
            private final int f178216b;

            ConstantValue(int i3, int i4) {
                this.f178216b = i4;
            }

            /* JADX INFO: renamed from: a */
            public static ConstantValue m154698a(int i3) {
                if (i3 == 0) {
                    return TRUE;
                }
                if (i3 == 1) {
                    return FALSE;
                }
                if (i3 != 2) {
                    return null;
                }
                return NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f178216b;
            }
        }

        static {
            Expression expression = new Expression(true);
            f178190o = expression;
            expression.m154652O();
        }

        private Expression(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178201m = (byte) -1;
            this.f178202n = -1;
            m154652O();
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
                                this.f178193d |= 1;
                                this.f178194f = codedInputStream.m155798s();
                            } else if (iM155779K == 16) {
                                this.f178193d |= 2;
                                this.f178195g = codedInputStream.m155798s();
                            } else if (iM155779K == 24) {
                                int iM155793n = codedInputStream.m155793n();
                                ConstantValue constantValueM154698a = ConstantValue.m154698a(iM155793n);
                                if (constantValueM154698a == null) {
                                    codedOutputStreamM155813J.m155871o0(iM155779K);
                                    codedOutputStreamM155813J.m155871o0(iM155793n);
                                } else {
                                    this.f178193d |= 4;
                                    this.f178196h = constantValueM154698a;
                                }
                            } else if (iM155779K == 34) {
                                Type.Builder builder = (this.f178193d & 8) == 8 ? this.f178197i.toBuilder() : null;
                                Type type = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178197i = type;
                                if (builder != null) {
                                    builder.mo154316h(type);
                                    this.f178197i = builder.m155120s();
                                }
                                this.f178193d |= 8;
                            } else if (iM155779K == 40) {
                                this.f178193d |= 16;
                                this.f178198j = codedInputStream.m155798s();
                            } else if (iM155779K == 50) {
                                if ((i3 & 32) != 32) {
                                    this.f178199k = new ArrayList();
                                    i3 |= 32;
                                }
                                this.f178199k.add(codedInputStream.m155800u(f178191p, extensionRegistryLite));
                            } else if (iM155779K == 58) {
                                if ((i3 & 64) != 64) {
                                    this.f178200l = new ArrayList();
                                    i3 |= 64;
                                }
                                this.f178200l.add(codedInputStream.m155800u(f178191p, extensionRegistryLite));
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        if ((i3 & 32) == 32) {
                            this.f178199k = Collections.unmodifiableList(this.f178199k);
                        }
                        if ((i3 & 64) == 64) {
                            this.f178200l = Collections.unmodifiableList(this.f178200l);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178192c = outputM155739p.m155758e();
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
            if ((i3 & 32) == 32) {
                this.f178199k = Collections.unmodifiableList(this.f178199k);
            }
            if ((i3 & 64) == 64) {
                this.f178200l = Collections.unmodifiableList(this.f178200l);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178192c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Expression(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178201m = (byte) -1;
            this.f178202n = -1;
            this.f178192c = builder.m155922f();
        }

        private Expression(boolean z2) {
            this.f178201m = (byte) -1;
            this.f178202n = -1;
            this.f178192c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: C */
        public static Expression m154651C() {
            return f178190o;
        }

        /* JADX INFO: renamed from: O */
        private void m154652O() {
            this.f178194f = 0;
            this.f178195g = 0;
            this.f178196h = ConstantValue.TRUE;
            this.f178197i = Type.m155032U();
            this.f178198j = 0;
            this.f178199k = Collections.emptyList();
            this.f178200l = Collections.emptyList();
        }

        /* JADX INFO: renamed from: P */
        public static Builder m154653P() {
            return Builder.m154684p();
        }

        /* JADX INFO: renamed from: Q */
        public static Builder m154654Q(Expression expression) {
            return m154653P().mo154316h(expression);
        }

        /* JADX INFO: renamed from: A */
        public int m154666A() {
            return this.f178199k.size();
        }

        /* JADX INFO: renamed from: B */
        public ConstantValue m154667B() {
            return this.f178196h;
        }

        /* JADX INFO: renamed from: D */
        public int m154668D() {
            return this.f178194f;
        }

        /* JADX INFO: renamed from: E */
        public Type m154669E() {
            return this.f178197i;
        }

        /* JADX INFO: renamed from: F */
        public int m154670F() {
            return this.f178198j;
        }

        /* JADX INFO: renamed from: G */
        public Expression m154671G(int i3) {
            return (Expression) this.f178200l.get(i3);
        }

        /* JADX INFO: renamed from: H */
        public int m154672H() {
            return this.f178200l.size();
        }

        /* JADX INFO: renamed from: I */
        public int m154673I() {
            return this.f178195g;
        }

        /* JADX INFO: renamed from: J */
        public boolean m154674J() {
            return (this.f178193d & 4) == 4;
        }

        /* JADX INFO: renamed from: K */
        public boolean m154675K() {
            return (this.f178193d & 1) == 1;
        }

        /* JADX INFO: renamed from: L */
        public boolean m154676L() {
            return (this.f178193d & 8) == 8;
        }

        /* JADX INFO: renamed from: M */
        public boolean m154677M() {
            return (this.f178193d & 16) == 16;
        }

        /* JADX INFO: renamed from: N */
        public boolean m154678N() {
            return (this.f178193d & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154653P();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154654Q(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f178193d & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178194f);
            }
            if ((this.f178193d & 2) == 2) {
                codedOutputStream.m155857a0(2, this.f178195g);
            }
            if ((this.f178193d & 4) == 4) {
                codedOutputStream.m155849S(3, this.f178196h.getNumber());
            }
            if ((this.f178193d & 8) == 8) {
                codedOutputStream.m155860d0(4, this.f178197i);
            }
            if ((this.f178193d & 16) == 16) {
                codedOutputStream.m155857a0(5, this.f178198j);
            }
            for (int i3 = 0; i3 < this.f178199k.size(); i3++) {
                codedOutputStream.m155860d0(6, (MessageLite) this.f178199k.get(i3));
            }
            for (int i4 = 0; i4 < this.f178200l.size(); i4++) {
                codedOutputStream.m155860d0(7, (MessageLite) this.f178200l.get(i4));
            }
            codedOutputStream.m155865i0(this.f178192c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178191p;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178202n;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178193d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178194f) : 0;
            if ((this.f178193d & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178195g);
            }
            if ((this.f178193d & 4) == 4) {
                iM155829o += CodedOutputStream.m155822h(3, this.f178196h.getNumber());
            }
            if ((this.f178193d & 8) == 8) {
                iM155829o += CodedOutputStream.m155833s(4, this.f178197i);
            }
            if ((this.f178193d & 16) == 16) {
                iM155829o += CodedOutputStream.m155829o(5, this.f178198j);
            }
            for (int i4 = 0; i4 < this.f178199k.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(6, (MessageLite) this.f178199k.get(i4));
            }
            for (int i5 = 0; i5 < this.f178200l.size(); i5++) {
                iM155829o += CodedOutputStream.m155833s(7, (MessageLite) this.f178200l.get(i5));
            }
            int size = iM155829o + this.f178192c.size();
            this.f178202n = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178201m;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (m154676L() && !m154669E().isInitialized()) {
                this.f178201m = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m154666A(); i3++) {
                if (!m154681z(i3).isInitialized()) {
                    this.f178201m = (byte) 0;
                    return false;
                }
            }
            for (int i4 = 0; i4 < m154672H(); i4++) {
                if (!m154671G(i4).isInitialized()) {
                    this.f178201m = (byte) 0;
                    return false;
                }
            }
            this.f178201m = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: z */
        public Expression m154681z(int i3) {
            return (Expression) this.f178199k.get(i3);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface ExpressionOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class Function extends GeneratedMessageLite.ExtendableMessage<Function> implements FunctionOrBuilder {

        /* JADX INFO: renamed from: x */
        private static final Function f178217x;

        /* JADX INFO: renamed from: y */
        public static Parser f178218y = new AbstractParser<Function>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Function mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Function(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178219d;

        /* JADX INFO: renamed from: f */
        private int f178220f;

        /* JADX INFO: renamed from: g */
        private int f178221g;

        /* JADX INFO: renamed from: h */
        private int f178222h;

        /* JADX INFO: renamed from: i */
        private int f178223i;

        /* JADX INFO: renamed from: j */
        private Type f178224j;

        /* JADX INFO: renamed from: k */
        private int f178225k;

        /* JADX INFO: renamed from: l */
        private List f178226l;

        /* JADX INFO: renamed from: m */
        private Type f178227m;

        /* JADX INFO: renamed from: n */
        private int f178228n;

        /* JADX INFO: renamed from: o */
        private List f178229o;

        /* JADX INFO: renamed from: p */
        private List f178230p;

        /* JADX INFO: renamed from: q */
        private int f178231q;

        /* JADX INFO: renamed from: r */
        private List f178232r;

        /* JADX INFO: renamed from: s */
        private TypeTable f178233s;

        /* JADX INFO: renamed from: t */
        private List f178234t;

        /* JADX INFO: renamed from: u */
        private Contract f178235u;

        /* JADX INFO: renamed from: v */
        private byte f178236v;

        /* JADX INFO: renamed from: w */
        private int f178237w;

        /* JADX INFO: loaded from: classes4.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Function, Builder> implements FunctionOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178238f;

            /* JADX INFO: renamed from: i */
            private int f178241i;

            /* JADX INFO: renamed from: k */
            private int f178243k;

            /* JADX INFO: renamed from: n */
            private int f178246n;

            /* JADX INFO: renamed from: g */
            private int f178239g = 6;

            /* JADX INFO: renamed from: h */
            private int f178240h = 6;

            /* JADX INFO: renamed from: j */
            private Type f178242j = Type.m155032U();

            /* JADX INFO: renamed from: l */
            private List f178244l = Collections.emptyList();

            /* JADX INFO: renamed from: m */
            private Type f178245m = Type.m155032U();

            /* JADX INFO: renamed from: o */
            private List f178247o = Collections.emptyList();

            /* JADX INFO: renamed from: p */
            private List f178248p = Collections.emptyList();

            /* JADX INFO: renamed from: q */
            private List f178249q = Collections.emptyList();

            /* JADX INFO: renamed from: r */
            private TypeTable f178250r = TypeTable.m155237t();

            /* JADX INFO: renamed from: s */
            private List f178251s = Collections.emptyList();

            /* JADX INFO: renamed from: t */
            private Contract f178252t = Contract.m154573r();

            private Builder() {
                m154759A();
            }

            /* JADX INFO: renamed from: A */
            private void m154759A() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m154761u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m154762v() {
                if ((this.f178238f & 512) != 512) {
                    this.f178248p = new ArrayList(this.f178248p);
                    this.f178238f |= 512;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m154763w() {
                if ((this.f178238f & 256) != 256) {
                    this.f178247o = new ArrayList(this.f178247o);
                    this.f178238f |= 256;
                }
            }

            /* JADX INFO: renamed from: x */
            private void m154764x() {
                if ((this.f178238f & 32) != 32) {
                    this.f178244l = new ArrayList(this.f178244l);
                    this.f178238f |= 32;
                }
            }

            /* JADX INFO: renamed from: y */
            private void m154765y() {
                if ((this.f178238f & 1024) != 1024) {
                    this.f178249q = new ArrayList(this.f178249q);
                    this.f178238f |= 1024;
                }
            }

            /* JADX INFO: renamed from: z */
            private void m154766z() {
                if ((this.f178238f & 4096) != 4096) {
                    this.f178251s = new ArrayList(this.f178251s);
                    this.f178238f |= 4096;
                }
            }

            /* JADX INFO: renamed from: B */
            public Builder m154767B(Contract contract) {
                if ((this.f178238f & Segment.SIZE) != 8192 || this.f178252t == Contract.m154573r()) {
                    this.f178252t = contract;
                } else {
                    this.f178252t = Contract.m154576w(this.f178252t).mo154316h(contract).m154587n();
                }
                this.f178238f |= Segment.SIZE;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Function function) {
                if (function == Function.m154720X()) {
                    return this;
                }
                if (function.m154750q0()) {
                    m154773H(function.m154734Z());
                }
                if (function.m154752s0()) {
                    m154775J(function.m154736b0());
                }
                if (function.m154751r0()) {
                    m154774I(function.m154735a0());
                }
                if (function.m154755v0()) {
                    m154771F(function.m154739e0());
                }
                if (function.m154756w0()) {
                    m154777L(function.m154740f0());
                }
                if (!function.f178226l.isEmpty()) {
                    if (this.f178244l.isEmpty()) {
                        this.f178244l = function.f178226l;
                        this.f178238f &= -33;
                    } else {
                        m154764x();
                        this.f178244l.addAll(function.f178226l);
                    }
                }
                if (function.m154753t0()) {
                    m154770E(function.m154737c0());
                }
                if (function.m154754u0()) {
                    m154776K(function.m154738d0());
                }
                if (!function.f178229o.isEmpty()) {
                    if (this.f178247o.isEmpty()) {
                        this.f178247o = function.f178229o;
                        this.f178238f &= -257;
                    } else {
                        m154763w();
                        this.f178247o.addAll(function.f178229o);
                    }
                }
                if (!function.f178230p.isEmpty()) {
                    if (this.f178248p.isEmpty()) {
                        this.f178248p = function.f178230p;
                        this.f178238f &= -513;
                    } else {
                        m154762v();
                        this.f178248p.addAll(function.f178230p);
                    }
                }
                if (!function.f178232r.isEmpty()) {
                    if (this.f178249q.isEmpty()) {
                        this.f178249q = function.f178232r;
                        this.f178238f &= -1025;
                    } else {
                        m154765y();
                        this.f178249q.addAll(function.f178232r);
                    }
                }
                if (function.m154757x0()) {
                    m154772G(function.m154744k0());
                }
                if (!function.f178234t.isEmpty()) {
                    if (this.f178251s.isEmpty()) {
                        this.f178251s = function.f178234t;
                        this.f178238f &= -4097;
                    } else {
                        m154766z();
                        this.f178251s.addAll(function.f178234t);
                    }
                }
                if (function.m154749p0()) {
                    m154767B(function.m154732W());
                }
                m155927p(function);
                m155923i(m155922f().m155741b(function.f178219d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Function function = null;
                try {
                    try {
                        Function function2 = (Function) Function.f178218y.mo154293d(codedInputStream, extensionRegistryLite);
                        if (function2 != null) {
                            mo154316h(function2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Function function3 = (Function) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            function = function3;
                            if (function != null) {
                                mo154316h(function);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (function != null) {
                        mo154316h(function);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: E */
            public Builder m154770E(Type type) {
                if ((this.f178238f & 64) != 64 || this.f178245m == Type.m155032U()) {
                    this.f178245m = type;
                } else {
                    this.f178245m = Type.m155035w0(this.f178245m).mo154316h(type).m155120s();
                }
                this.f178238f |= 64;
                return this;
            }

            /* JADX INFO: renamed from: F */
            public Builder m154771F(Type type) {
                if ((this.f178238f & 8) != 8 || this.f178242j == Type.m155032U()) {
                    this.f178242j = type;
                } else {
                    this.f178242j = Type.m155035w0(this.f178242j).mo154316h(type).m155120s();
                }
                this.f178238f |= 8;
                return this;
            }

            /* JADX INFO: renamed from: G */
            public Builder m154772G(TypeTable typeTable) {
                if ((this.f178238f & C13781a.f101803n) != 2048 || this.f178250r == TypeTable.m155237t()) {
                    this.f178250r = typeTable;
                } else {
                    this.f178250r = TypeTable.m155231B(this.f178250r).mo154316h(typeTable).m155252n();
                }
                this.f178238f |= C13781a.f101803n;
                return this;
            }

            /* JADX INFO: renamed from: H */
            public Builder m154773H(int i3) {
                this.f178238f |= 1;
                this.f178239g = i3;
                return this;
            }

            /* JADX INFO: renamed from: I */
            public Builder m154774I(int i3) {
                this.f178238f |= 4;
                this.f178241i = i3;
                return this;
            }

            /* JADX INFO: renamed from: J */
            public Builder m154775J(int i3) {
                this.f178238f |= 2;
                this.f178240h = i3;
                return this;
            }

            /* JADX INFO: renamed from: K */
            public Builder m154776K(int i3) {
                this.f178238f |= 128;
                this.f178246n = i3;
                return this;
            }

            /* JADX INFO: renamed from: L */
            public Builder m154777L(int i3) {
                this.f178238f |= 16;
                this.f178243k = i3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Function build() {
                Function functionM154779s = m154779s();
                if (functionM154779s.isInitialized()) {
                    return functionM154779s;
                }
                throw AbstractMessageLite.Builder.m155717d(functionM154779s);
            }

            /* JADX INFO: renamed from: s */
            public Function m154779s() {
                Function function = new Function(this);
                int i3 = this.f178238f;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                function.f178221g = this.f178239g;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                function.f178222h = this.f178240h;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                function.f178223i = this.f178241i;
                if ((i3 & 8) == 8) {
                    i4 |= 8;
                }
                function.f178224j = this.f178242j;
                if ((i3 & 16) == 16) {
                    i4 |= 16;
                }
                function.f178225k = this.f178243k;
                if ((this.f178238f & 32) == 32) {
                    this.f178244l = Collections.unmodifiableList(this.f178244l);
                    this.f178238f &= -33;
                }
                function.f178226l = this.f178244l;
                if ((i3 & 64) == 64) {
                    i4 |= 32;
                }
                function.f178227m = this.f178245m;
                if ((i3 & 128) == 128) {
                    i4 |= 64;
                }
                function.f178228n = this.f178246n;
                if ((this.f178238f & 256) == 256) {
                    this.f178247o = Collections.unmodifiableList(this.f178247o);
                    this.f178238f &= -257;
                }
                function.f178229o = this.f178247o;
                if ((this.f178238f & 512) == 512) {
                    this.f178248p = Collections.unmodifiableList(this.f178248p);
                    this.f178238f &= -513;
                }
                function.f178230p = this.f178248p;
                if ((this.f178238f & 1024) == 1024) {
                    this.f178249q = Collections.unmodifiableList(this.f178249q);
                    this.f178238f &= -1025;
                }
                function.f178232r = this.f178249q;
                if ((i3 & C13781a.f101803n) == 2048) {
                    i4 |= 128;
                }
                function.f178233s = this.f178250r;
                if ((this.f178238f & 4096) == 4096) {
                    this.f178251s = Collections.unmodifiableList(this.f178251s);
                    this.f178238f &= -4097;
                }
                function.f178234t = this.f178251s;
                if ((i3 & Segment.SIZE) == 8192) {
                    i4 |= 256;
                }
                function.f178235u = this.f178252t;
                function.f178220f = i4;
                return function;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154761u().mo154316h(m154779s());
            }
        }

        static {
            Function function = new Function(true);
            f178217x = function;
            function.m154723y0();
        }

        private Function(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178231q = -1;
            this.f178236v = (byte) -1;
            this.f178237w = -1;
            m154723y0();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        switch (iM155779K) {
                            case 0:
                                break;
                            case 8:
                                this.f178220f |= 2;
                                this.f178222h = codedInputStream.m155798s();
                                continue;
                            case 16:
                                this.f178220f |= 4;
                                this.f178223i = codedInputStream.m155798s();
                                continue;
                            case 26:
                                Type.Builder builder = (this.f178220f & 8) == 8 ? this.f178224j.toBuilder() : null;
                                Type type = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178224j = type;
                                if (builder != null) {
                                    builder.mo154316h(type);
                                    this.f178224j = builder.m155120s();
                                }
                                this.f178220f |= 8;
                                continue;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                if ((i3 & 32) != 32) {
                                    this.f178226l = new ArrayList();
                                    i3 |= 32;
                                }
                                this.f178226l.add(codedInputStream.m155800u(TypeParameter.f178451q, extensionRegistryLite));
                                continue;
                            case 42:
                                Type.Builder builder2 = (this.f178220f & 32) == 32 ? this.f178227m.toBuilder() : null;
                                Type type2 = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178227m = type2;
                                if (builder2 != null) {
                                    builder2.mo154316h(type2);
                                    this.f178227m = builder2.m155120s();
                                }
                                this.f178220f |= 32;
                                continue;
                            case 50:
                                if ((i3 & 1024) != 1024) {
                                    this.f178232r = new ArrayList();
                                    i3 |= 1024;
                                }
                                this.f178232r.add(codedInputStream.m155800u(ValueParameter.f178488p, extensionRegistryLite));
                                continue;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                this.f178220f |= 16;
                                this.f178225k = codedInputStream.m155798s();
                                continue;
                            case 64:
                                this.f178220f |= 64;
                                this.f178228n = codedInputStream.m155798s();
                                continue;
                            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                this.f178220f |= 1;
                                this.f178221g = codedInputStream.m155798s();
                                continue;
                            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                if ((i3 & 256) != 256) {
                                    this.f178229o = new ArrayList();
                                    i3 |= 256;
                                }
                                this.f178229o.add(codedInputStream.m155800u(Type.f178371x, extensionRegistryLite));
                                continue;
                            case 88:
                                if ((i3 & 512) != 512) {
                                    this.f178230p = new ArrayList();
                                    i3 |= 512;
                                }
                                this.f178230p.add(Integer.valueOf(codedInputStream.m155798s()));
                                continue;
                            case 90:
                                int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 512) != 512 && codedInputStream.m155786e() > 0) {
                                    this.f178230p = new ArrayList();
                                    i3 |= 512;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178230p.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j);
                                continue;
                            case 242:
                                TypeTable.Builder builder3 = (this.f178220f & 128) == 128 ? this.f178233s.toBuilder() : null;
                                TypeTable typeTable = (TypeTable) codedInputStream.m155800u(TypeTable.f178477k, extensionRegistryLite);
                                this.f178233s = typeTable;
                                if (builder3 != null) {
                                    builder3.mo154316h(typeTable);
                                    this.f178233s = builder3.m155252n();
                                }
                                this.f178220f |= 128;
                                continue;
                            case 248:
                                if ((i3 & 4096) != 4096) {
                                    this.f178234t = new ArrayList();
                                    i3 |= 4096;
                                }
                                this.f178234t.add(Integer.valueOf(codedInputStream.m155798s()));
                                continue;
                            case IronSourceConstants.INTERSTITIAL_DAILY_CAPPED /* 250 */:
                                int iM155789j2 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 4096) != 4096 && codedInputStream.m155786e() > 0) {
                                    this.f178234t = new ArrayList();
                                    i3 |= 4096;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178234t.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j2);
                                continue;
                            case 258:
                                Contract.Builder builder4 = (this.f178220f & 256) == 256 ? this.f178235u.toBuilder() : null;
                                Contract contract = (Contract) codedInputStream.m155800u(Contract.f178147i, extensionRegistryLite);
                                this.f178235u = contract;
                                if (builder4 != null) {
                                    builder4.mo154316h(contract);
                                    this.f178235u = builder4.m154587n();
                                }
                                this.f178220f |= 256;
                                continue;
                            default:
                                if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                    break;
                                }
                                break;
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.m155958j(this);
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if ((i3 & 32) == 32) {
                        this.f178226l = Collections.unmodifiableList(this.f178226l);
                    }
                    if ((i3 & 1024) == 1024) {
                        this.f178232r = Collections.unmodifiableList(this.f178232r);
                    }
                    if ((i3 & 256) == 256) {
                        this.f178229o = Collections.unmodifiableList(this.f178229o);
                    }
                    if ((i3 & 512) == 512) {
                        this.f178230p = Collections.unmodifiableList(this.f178230p);
                    }
                    if ((i3 & 4096) == 4096) {
                        this.f178234t = Collections.unmodifiableList(this.f178234t);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178219d = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if ((i3 & 32) == 32) {
                this.f178226l = Collections.unmodifiableList(this.f178226l);
            }
            if ((i3 & 1024) == 1024) {
                this.f178232r = Collections.unmodifiableList(this.f178232r);
            }
            if ((i3 & 256) == 256) {
                this.f178229o = Collections.unmodifiableList(this.f178229o);
            }
            if ((i3 & 512) == 512) {
                this.f178230p = Collections.unmodifiableList(this.f178230p);
            }
            if ((i3 & 4096) == 4096) {
                this.f178234t = Collections.unmodifiableList(this.f178234t);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178219d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Function(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178231q = -1;
            this.f178236v = (byte) -1;
            this.f178237w = -1;
            this.f178219d = extendableBuilder.m155922f();
        }

        private Function(boolean z2) {
            this.f178231q = -1;
            this.f178236v = (byte) -1;
            this.f178237w = -1;
            this.f178219d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: A0 */
        public static Builder m154701A0(Function function) {
            return m154725z0().mo154316h(function);
        }

        /* JADX INFO: renamed from: C0 */
        public static Function m154704C0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Function) f178218y.mo155721b(inputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: X */
        public static Function m154720X() {
            return f178217x;
        }

        /* JADX INFO: renamed from: y0 */
        private void m154723y0() {
            this.f178221g = 6;
            this.f178222h = 6;
            this.f178223i = 0;
            this.f178224j = Type.m155032U();
            this.f178225k = 0;
            this.f178226l = Collections.emptyList();
            this.f178227m = Type.m155032U();
            this.f178228n = 0;
            this.f178229o = Collections.emptyList();
            this.f178230p = Collections.emptyList();
            this.f178232r = Collections.emptyList();
            this.f178233s = TypeTable.m155237t();
            this.f178234t = Collections.emptyList();
            this.f178235u = Contract.m154573r();
        }

        /* JADX INFO: renamed from: z0 */
        public static Builder m154725z0() {
            return Builder.m154761u();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154725z0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154701A0(this);
        }

        /* JADX INFO: renamed from: S */
        public Type m154728S(int i3) {
            return (Type) this.f178229o.get(i3);
        }

        /* JADX INFO: renamed from: T */
        public int m154729T() {
            return this.f178229o.size();
        }

        /* JADX INFO: renamed from: U */
        public List m154730U() {
            return this.f178230p;
        }

        /* JADX INFO: renamed from: V */
        public List m154731V() {
            return this.f178229o;
        }

        /* JADX INFO: renamed from: W */
        public Contract m154732W() {
            return this.f178235u;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public Function getDefaultInstanceForType() {
            return f178217x;
        }

        /* JADX INFO: renamed from: Z */
        public int m154734Z() {
            return this.f178221g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178220f & 2) == 2) {
                codedOutputStream.m155857a0(1, this.f178222h);
            }
            if ((this.f178220f & 4) == 4) {
                codedOutputStream.m155857a0(2, this.f178223i);
            }
            if ((this.f178220f & 8) == 8) {
                codedOutputStream.m155860d0(3, this.f178224j);
            }
            for (int i3 = 0; i3 < this.f178226l.size(); i3++) {
                codedOutputStream.m155860d0(4, (MessageLite) this.f178226l.get(i3));
            }
            if ((this.f178220f & 32) == 32) {
                codedOutputStream.m155860d0(5, this.f178227m);
            }
            for (int i4 = 0; i4 < this.f178232r.size(); i4++) {
                codedOutputStream.m155860d0(6, (MessageLite) this.f178232r.get(i4));
            }
            if ((this.f178220f & 16) == 16) {
                codedOutputStream.m155857a0(7, this.f178225k);
            }
            if ((this.f178220f & 64) == 64) {
                codedOutputStream.m155857a0(8, this.f178228n);
            }
            if ((this.f178220f & 1) == 1) {
                codedOutputStream.m155857a0(9, this.f178221g);
            }
            for (int i5 = 0; i5 < this.f178229o.size(); i5++) {
                codedOutputStream.m155860d0(10, (MessageLite) this.f178229o.get(i5));
            }
            if (m154730U().size() > 0) {
                codedOutputStream.m155871o0(90);
                codedOutputStream.m155871o0(this.f178231q);
            }
            for (int i6 = 0; i6 < this.f178230p.size(); i6++) {
                codedOutputStream.m155858b0(((Integer) this.f178230p.get(i6)).intValue());
            }
            if ((this.f178220f & 128) == 128) {
                codedOutputStream.m155860d0(30, this.f178233s);
            }
            for (int i7 = 0; i7 < this.f178234t.size(); i7++) {
                codedOutputStream.m155857a0(31, ((Integer) this.f178234t.get(i7)).intValue());
            }
            if ((this.f178220f & 256) == 256) {
                codedOutputStream.m155860d0(32, this.f178235u);
            }
            extensionWriterM155936v.m155937a(19000, codedOutputStream);
            codedOutputStream.m155865i0(this.f178219d);
        }

        /* JADX INFO: renamed from: a0 */
        public int m154735a0() {
            return this.f178223i;
        }

        /* JADX INFO: renamed from: b0 */
        public int m154736b0() {
            return this.f178222h;
        }

        /* JADX INFO: renamed from: c0 */
        public Type m154737c0() {
            return this.f178227m;
        }

        /* JADX INFO: renamed from: d0 */
        public int m154738d0() {
            return this.f178228n;
        }

        /* JADX INFO: renamed from: e0 */
        public Type m154739e0() {
            return this.f178224j;
        }

        /* JADX INFO: renamed from: f0 */
        public int m154740f0() {
            return this.f178225k;
        }

        /* JADX INFO: renamed from: g0 */
        public TypeParameter m154741g0(int i3) {
            return (TypeParameter) this.f178226l.get(i3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178218y;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178237w;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178220f & 2) == 2 ? CodedOutputStream.m155829o(1, this.f178222h) : 0;
            if ((this.f178220f & 4) == 4) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178223i);
            }
            if ((this.f178220f & 8) == 8) {
                iM155829o += CodedOutputStream.m155833s(3, this.f178224j);
            }
            for (int i4 = 0; i4 < this.f178226l.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(4, (MessageLite) this.f178226l.get(i4));
            }
            if ((this.f178220f & 32) == 32) {
                iM155829o += CodedOutputStream.m155833s(5, this.f178227m);
            }
            for (int i5 = 0; i5 < this.f178232r.size(); i5++) {
                iM155829o += CodedOutputStream.m155833s(6, (MessageLite) this.f178232r.get(i5));
            }
            if ((this.f178220f & 16) == 16) {
                iM155829o += CodedOutputStream.m155829o(7, this.f178225k);
            }
            if ((this.f178220f & 64) == 64) {
                iM155829o += CodedOutputStream.m155829o(8, this.f178228n);
            }
            if ((this.f178220f & 1) == 1) {
                iM155829o += CodedOutputStream.m155829o(9, this.f178221g);
            }
            for (int i6 = 0; i6 < this.f178229o.size(); i6++) {
                iM155829o += CodedOutputStream.m155833s(10, (MessageLite) this.f178229o.get(i6));
            }
            int iM155830p = 0;
            for (int i7 = 0; i7 < this.f178230p.size(); i7++) {
                iM155830p += CodedOutputStream.m155830p(((Integer) this.f178230p.get(i7)).intValue());
            }
            int iM155833s = iM155829o + iM155830p;
            if (!m154730U().isEmpty()) {
                iM155833s = iM155833s + 1 + CodedOutputStream.m155830p(iM155830p);
            }
            this.f178231q = iM155830p;
            if ((this.f178220f & 128) == 128) {
                iM155833s += CodedOutputStream.m155833s(30, this.f178233s);
            }
            int iM155830p2 = 0;
            for (int i8 = 0; i8 < this.f178234t.size(); i8++) {
                iM155830p2 += CodedOutputStream.m155830p(((Integer) this.f178234t.get(i8)).intValue());
            }
            int size = iM155833s + iM155830p2 + (m154748o0().size() * 2);
            if ((this.f178220f & 256) == 256) {
                size += CodedOutputStream.m155833s(32, this.f178235u);
            }
            int iM155931q = size + m155931q() + this.f178219d.size();
            this.f178237w = iM155931q;
            return iM155931q;
        }

        /* JADX INFO: renamed from: i0 */
        public int m154742i0() {
            return this.f178226l.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178236v;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (!m154751r0()) {
                this.f178236v = (byte) 0;
                return false;
            }
            if (m154755v0() && !m154739e0().isInitialized()) {
                this.f178236v = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m154742i0(); i3++) {
                if (!m154741g0(i3).isInitialized()) {
                    this.f178236v = (byte) 0;
                    return false;
                }
            }
            if (m154753t0() && !m154737c0().isInitialized()) {
                this.f178236v = (byte) 0;
                return false;
            }
            for (int i4 = 0; i4 < m154729T(); i4++) {
                if (!m154728S(i4).isInitialized()) {
                    this.f178236v = (byte) 0;
                    return false;
                }
            }
            for (int i5 = 0; i5 < m154746m0(); i5++) {
                if (!m154745l0(i5).isInitialized()) {
                    this.f178236v = (byte) 0;
                    return false;
                }
            }
            if (m154757x0() && !m154744k0().isInitialized()) {
                this.f178236v = (byte) 0;
                return false;
            }
            if (m154749p0() && !m154732W().isInitialized()) {
                this.f178236v = (byte) 0;
                return false;
            }
            if (m155930p()) {
                this.f178236v = (byte) 1;
                return true;
            }
            this.f178236v = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: j0 */
        public List m154743j0() {
            return this.f178226l;
        }

        /* JADX INFO: renamed from: k0 */
        public TypeTable m154744k0() {
            return this.f178233s;
        }

        /* JADX INFO: renamed from: l0 */
        public ValueParameter m154745l0(int i3) {
            return (ValueParameter) this.f178232r.get(i3);
        }

        /* JADX INFO: renamed from: m0 */
        public int m154746m0() {
            return this.f178232r.size();
        }

        /* JADX INFO: renamed from: n0 */
        public List m154747n0() {
            return this.f178232r;
        }

        /* JADX INFO: renamed from: o0 */
        public List m154748o0() {
            return this.f178234t;
        }

        /* JADX INFO: renamed from: p0 */
        public boolean m154749p0() {
            return (this.f178220f & 256) == 256;
        }

        /* JADX INFO: renamed from: q0 */
        public boolean m154750q0() {
            return (this.f178220f & 1) == 1;
        }

        /* JADX INFO: renamed from: r0 */
        public boolean m154751r0() {
            return (this.f178220f & 4) == 4;
        }

        /* JADX INFO: renamed from: s0 */
        public boolean m154752s0() {
            return (this.f178220f & 2) == 2;
        }

        /* JADX INFO: renamed from: t0 */
        public boolean m154753t0() {
            return (this.f178220f & 32) == 32;
        }

        /* JADX INFO: renamed from: u0 */
        public boolean m154754u0() {
            return (this.f178220f & 64) == 64;
        }

        /* JADX INFO: renamed from: v0 */
        public boolean m154755v0() {
            return (this.f178220f & 8) == 8;
        }

        /* JADX INFO: renamed from: w0 */
        public boolean m154756w0() {
            return (this.f178220f & 16) == 16;
        }

        /* JADX INFO: renamed from: x0 */
        public boolean m154757x0() {
            return (this.f178220f & 128) == 128;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface FunctionOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum MemberKind implements Internal.EnumLite {
        DECLARATION(0, 0),
        FAKE_OVERRIDE(1, 1),
        DELEGATION(2, 2),
        SYNTHESIZED(3, 3);


        /* JADX INFO: renamed from: h */
        private static Internal.EnumLiteMap f178257h = new Internal.EnumLiteMap<MemberKind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.MemberKind.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MemberKind findValueByNumber(int i3) {
                return MemberKind.m154781a(i3);
            }
        };

        /* JADX INFO: renamed from: b */
        private final int f178259b;

        MemberKind(int i3, int i4) {
            this.f178259b = i4;
        }

        /* JADX INFO: renamed from: a */
        public static MemberKind m154781a(int i3) {
            if (i3 == 0) {
                return DECLARATION;
            }
            if (i3 == 1) {
                return FAKE_OVERRIDE;
            }
            if (i3 == 2) {
                return DELEGATION;
            }
            if (i3 != 3) {
                return null;
            }
            return SYNTHESIZED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f178259b;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum Modality implements Internal.EnumLite {
        FINAL(0, 0),
        OPEN(1, 1),
        ABSTRACT(2, 2),
        SEALED(3, 3);


        /* JADX INFO: renamed from: h */
        private static Internal.EnumLiteMap f178264h = new Internal.EnumLiteMap<Modality>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Modality.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Modality findValueByNumber(int i3) {
                return Modality.m154783a(i3);
            }
        };

        /* JADX INFO: renamed from: b */
        private final int f178266b;

        Modality(int i3, int i4) {
            this.f178266b = i4;
        }

        /* JADX INFO: renamed from: a */
        public static Modality m154783a(int i3) {
            if (i3 == 0) {
                return FINAL;
            }
            if (i3 == 1) {
                return OPEN;
            }
            if (i3 == 2) {
                return ABSTRACT;
            }
            if (i3 != 3) {
                return null;
            }
            return SEALED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f178266b;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Package extends GeneratedMessageLite.ExtendableMessage<Package> implements PackageOrBuilder {

        /* JADX INFO: renamed from: n */
        private static final Package f178267n;

        /* JADX INFO: renamed from: o */
        public static Parser f178268o = new AbstractParser<Package>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Package mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Package(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178269d;

        /* JADX INFO: renamed from: f */
        private int f178270f;

        /* JADX INFO: renamed from: g */
        private List f178271g;

        /* JADX INFO: renamed from: h */
        private List f178272h;

        /* JADX INFO: renamed from: i */
        private List f178273i;

        /* JADX INFO: renamed from: j */
        private TypeTable f178274j;

        /* JADX INFO: renamed from: k */
        private VersionRequirementTable f178275k;

        /* JADX INFO: renamed from: l */
        private byte f178276l;

        /* JADX INFO: renamed from: m */
        private int f178277m;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Package, Builder> implements PackageOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178278f;

            /* JADX INFO: renamed from: g */
            private List f178279g = Collections.emptyList();

            /* JADX INFO: renamed from: h */
            private List f178280h = Collections.emptyList();

            /* JADX INFO: renamed from: i */
            private List f178281i = Collections.emptyList();

            /* JADX INFO: renamed from: j */
            private TypeTable f178282j = TypeTable.m155237t();

            /* JADX INFO: renamed from: k */
            private VersionRequirementTable f178283k = VersionRequirementTable.m155347r();

            private Builder() {
                m154822y();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m154818u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m154819v() {
                if ((this.f178278f & 1) != 1) {
                    this.f178279g = new ArrayList(this.f178279g);
                    this.f178278f |= 1;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m154820w() {
                if ((this.f178278f & 2) != 2) {
                    this.f178280h = new ArrayList(this.f178280h);
                    this.f178278f |= 2;
                }
            }

            /* JADX INFO: renamed from: x */
            private void m154821x() {
                if ((this.f178278f & 4) != 4) {
                    this.f178281i = new ArrayList(this.f178281i);
                    this.f178278f |= 4;
                }
            }

            /* JADX INFO: renamed from: y */
            private void m154822y() {
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Package r2 = null;
                try {
                    try {
                        Package r3 = (Package) Package.f178268o.mo154293d(codedInputStream, extensionRegistryLite);
                        if (r3 != null) {
                            mo154316h(r3);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Package r4 = (Package) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            r2 = r4;
                            if (r2 != null) {
                                mo154316h(r2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (r2 != null) {
                        mo154316h(r2);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: B */
            public Builder m154824B(TypeTable typeTable) {
                if ((this.f178278f & 8) != 8 || this.f178282j == TypeTable.m155237t()) {
                    this.f178282j = typeTable;
                } else {
                    this.f178282j = TypeTable.m155231B(this.f178282j).mo154316h(typeTable).m155252n();
                }
                this.f178278f |= 8;
                return this;
            }

            /* JADX INFO: renamed from: C */
            public Builder m154825C(VersionRequirementTable versionRequirementTable) {
                if ((this.f178278f & 16) != 16 || this.f178283k == VersionRequirementTable.m155347r()) {
                    this.f178283k = versionRequirementTable;
                } else {
                    this.f178283k = VersionRequirementTable.m155350w(this.f178283k).mo154316h(versionRequirementTable).m155361n();
                }
                this.f178278f |= 16;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Package build() {
                Package packageM154827s = m154827s();
                if (packageM154827s.isInitialized()) {
                    return packageM154827s;
                }
                throw AbstractMessageLite.Builder.m155717d(packageM154827s);
            }

            /* JADX INFO: renamed from: s */
            public Package m154827s() {
                Package r2 = new Package(this);
                int i3 = this.f178278f;
                if ((i3 & 1) == 1) {
                    this.f178279g = Collections.unmodifiableList(this.f178279g);
                    this.f178278f &= -2;
                }
                r2.f178271g = this.f178279g;
                if ((this.f178278f & 2) == 2) {
                    this.f178280h = Collections.unmodifiableList(this.f178280h);
                    this.f178278f &= -3;
                }
                r2.f178272h = this.f178280h;
                if ((this.f178278f & 4) == 4) {
                    this.f178281i = Collections.unmodifiableList(this.f178281i);
                    this.f178278f &= -5;
                }
                r2.f178273i = this.f178281i;
                int i4 = (i3 & 8) != 8 ? 0 : 1;
                r2.f178274j = this.f178282j;
                if ((i3 & 16) == 16) {
                    i4 |= 2;
                }
                r2.f178275k = this.f178283k;
                r2.f178270f = i4;
                return r2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154818u().mo154316h(m154827s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Package r3) {
                if (r3 == Package.m154792H()) {
                    return this;
                }
                if (!r3.f178271g.isEmpty()) {
                    if (this.f178279g.isEmpty()) {
                        this.f178279g = r3.f178271g;
                        this.f178278f &= -2;
                    } else {
                        m154819v();
                        this.f178279g.addAll(r3.f178271g);
                    }
                }
                if (!r3.f178272h.isEmpty()) {
                    if (this.f178280h.isEmpty()) {
                        this.f178280h = r3.f178272h;
                        this.f178278f &= -3;
                    } else {
                        m154820w();
                        this.f178280h.addAll(r3.f178272h);
                    }
                }
                if (!r3.f178273i.isEmpty()) {
                    if (this.f178281i.isEmpty()) {
                        this.f178281i = r3.f178273i;
                        this.f178278f &= -5;
                    } else {
                        m154821x();
                        this.f178281i.addAll(r3.f178273i);
                    }
                }
                if (r3.m154812U()) {
                    m154824B(r3.m154810S());
                }
                if (r3.m154813V()) {
                    m154825C(r3.m154811T());
                }
                m155927p(r3);
                m155923i(m155922f().m155741b(r3.f178269d));
                return this;
            }
        }

        static {
            Package r2 = new Package(true);
            f178267n = r2;
            r2.m154793W();
        }

        private Package(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178276l = (byte) -1;
            this.f178277m = -1;
            m154793W();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 26) {
                                if ((i3 & 1) != 1) {
                                    this.f178271g = new ArrayList();
                                    i3 |= 1;
                                }
                                this.f178271g.add(codedInputStream.m155800u(Function.f178218y, extensionRegistryLite));
                            } else if (iM155779K == 34) {
                                if ((i3 & 2) != 2) {
                                    this.f178272h = new ArrayList();
                                    i3 |= 2;
                                }
                                this.f178272h.add(codedInputStream.m155800u(Property.f178300y, extensionRegistryLite));
                            } else if (iM155779K != 42) {
                                if (iM155779K == 242) {
                                    TypeTable.Builder builder = (this.f178270f & 1) == 1 ? this.f178274j.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) codedInputStream.m155800u(TypeTable.f178477k, extensionRegistryLite);
                                    this.f178274j = typeTable;
                                    if (builder != null) {
                                        builder.mo154316h(typeTable);
                                        this.f178274j = builder.m155252n();
                                    }
                                    this.f178270f |= 1;
                                } else if (iM155779K == 258) {
                                    VersionRequirementTable.Builder builder2 = (this.f178270f & 2) == 2 ? this.f178275k.toBuilder() : null;
                                    VersionRequirementTable versionRequirementTable = (VersionRequirementTable) codedInputStream.m155800u(VersionRequirementTable.f178538i, extensionRegistryLite);
                                    this.f178275k = versionRequirementTable;
                                    if (builder2 != null) {
                                        builder2.mo154316h(versionRequirementTable);
                                        this.f178275k = builder2.m155361n();
                                    }
                                    this.f178270f |= 2;
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            } else {
                                if ((i3 & 4) != 4) {
                                    this.f178273i = new ArrayList();
                                    i3 |= 4;
                                }
                                this.f178273i.add(codedInputStream.m155800u(TypeAlias.f178426s, extensionRegistryLite));
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        if ((i3 & 1) == 1) {
                            this.f178271g = Collections.unmodifiableList(this.f178271g);
                        }
                        if ((i3 & 2) == 2) {
                            this.f178272h = Collections.unmodifiableList(this.f178272h);
                        }
                        if ((i3 & 4) == 4) {
                            this.f178273i = Collections.unmodifiableList(this.f178273i);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178269d = outputM155739p.m155758e();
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
            if ((i3 & 1) == 1) {
                this.f178271g = Collections.unmodifiableList(this.f178271g);
            }
            if ((i3 & 2) == 2) {
                this.f178272h = Collections.unmodifiableList(this.f178272h);
            }
            if ((i3 & 4) == 4) {
                this.f178273i = Collections.unmodifiableList(this.f178273i);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178269d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Package(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178276l = (byte) -1;
            this.f178277m = -1;
            this.f178269d = extendableBuilder.m155922f();
        }

        private Package(boolean z2) {
            this.f178276l = (byte) -1;
            this.f178277m = -1;
            this.f178269d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: H */
        public static Package m154792H() {
            return f178267n;
        }

        /* JADX INFO: renamed from: W */
        private void m154793W() {
            this.f178271g = Collections.emptyList();
            this.f178272h = Collections.emptyList();
            this.f178273i = Collections.emptyList();
            this.f178274j = TypeTable.m155237t();
            this.f178275k = VersionRequirementTable.m155347r();
        }

        /* JADX INFO: renamed from: X */
        public static Builder m154794X() {
            return Builder.m154818u();
        }

        /* JADX INFO: renamed from: Y */
        public static Builder m154795Y(Package r2) {
            return m154794X().mo154316h(r2);
        }

        /* JADX INFO: renamed from: a0 */
        public static Package m154796a0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Package) f178268o.mo155721b(inputStream, extensionRegistryLite);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Package getDefaultInstanceForType() {
            return f178267n;
        }

        /* JADX INFO: renamed from: J */
        public Function m154801J(int i3) {
            return (Function) this.f178271g.get(i3);
        }

        /* JADX INFO: renamed from: K */
        public int m154802K() {
            return this.f178271g.size();
        }

        /* JADX INFO: renamed from: L */
        public List m154803L() {
            return this.f178271g;
        }

        /* JADX INFO: renamed from: M */
        public Property m154804M(int i3) {
            return (Property) this.f178272h.get(i3);
        }

        /* JADX INFO: renamed from: N */
        public int m154805N() {
            return this.f178272h.size();
        }

        /* JADX INFO: renamed from: O */
        public List m154806O() {
            return this.f178272h;
        }

        /* JADX INFO: renamed from: P */
        public TypeAlias m154807P(int i3) {
            return (TypeAlias) this.f178273i.get(i3);
        }

        /* JADX INFO: renamed from: Q */
        public int m154808Q() {
            return this.f178273i.size();
        }

        /* JADX INFO: renamed from: R */
        public List m154809R() {
            return this.f178273i;
        }

        /* JADX INFO: renamed from: S */
        public TypeTable m154810S() {
            return this.f178274j;
        }

        /* JADX INFO: renamed from: T */
        public VersionRequirementTable m154811T() {
            return this.f178275k;
        }

        /* JADX INFO: renamed from: U */
        public boolean m154812U() {
            return (this.f178270f & 1) == 1;
        }

        /* JADX INFO: renamed from: V */
        public boolean m154813V() {
            return (this.f178270f & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154794X();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            for (int i3 = 0; i3 < this.f178271g.size(); i3++) {
                codedOutputStream.m155860d0(3, (MessageLite) this.f178271g.get(i3));
            }
            for (int i4 = 0; i4 < this.f178272h.size(); i4++) {
                codedOutputStream.m155860d0(4, (MessageLite) this.f178272h.get(i4));
            }
            for (int i5 = 0; i5 < this.f178273i.size(); i5++) {
                codedOutputStream.m155860d0(5, (MessageLite) this.f178273i.get(i5));
            }
            if ((this.f178270f & 1) == 1) {
                codedOutputStream.m155860d0(30, this.f178274j);
            }
            if ((this.f178270f & 2) == 2) {
                codedOutputStream.m155860d0(32, this.f178275k);
            }
            extensionWriterM155936v.m155937a(200, codedOutputStream);
            codedOutputStream.m155865i0(this.f178269d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154795Y(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178268o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178277m;
            if (i3 != -1) {
                return i3;
            }
            int iM155833s = 0;
            for (int i4 = 0; i4 < this.f178271g.size(); i4++) {
                iM155833s += CodedOutputStream.m155833s(3, (MessageLite) this.f178271g.get(i4));
            }
            for (int i5 = 0; i5 < this.f178272h.size(); i5++) {
                iM155833s += CodedOutputStream.m155833s(4, (MessageLite) this.f178272h.get(i5));
            }
            for (int i6 = 0; i6 < this.f178273i.size(); i6++) {
                iM155833s += CodedOutputStream.m155833s(5, (MessageLite) this.f178273i.get(i6));
            }
            if ((this.f178270f & 1) == 1) {
                iM155833s += CodedOutputStream.m155833s(30, this.f178274j);
            }
            if ((this.f178270f & 2) == 2) {
                iM155833s += CodedOutputStream.m155833s(32, this.f178275k);
            }
            int iM155931q = iM155833s + m155931q() + this.f178269d.size();
            this.f178277m = iM155931q;
            return iM155931q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178276l;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            for (int i3 = 0; i3 < m154802K(); i3++) {
                if (!m154801J(i3).isInitialized()) {
                    this.f178276l = (byte) 0;
                    return false;
                }
            }
            for (int i4 = 0; i4 < m154805N(); i4++) {
                if (!m154804M(i4).isInitialized()) {
                    this.f178276l = (byte) 0;
                    return false;
                }
            }
            for (int i5 = 0; i5 < m154808Q(); i5++) {
                if (!m154807P(i5).isInitialized()) {
                    this.f178276l = (byte) 0;
                    return false;
                }
            }
            if (m154812U() && !m154810S().isInitialized()) {
                this.f178276l = (byte) 0;
                return false;
            }
            if (m155930p()) {
                this.f178276l = (byte) 1;
                return true;
            }
            this.f178276l = (byte) 0;
            return false;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class PackageFragment extends GeneratedMessageLite.ExtendableMessage<PackageFragment> implements PackageFragmentOrBuilder {

        /* JADX INFO: renamed from: m */
        private static final PackageFragment f178284m;

        /* JADX INFO: renamed from: n */
        public static Parser f178285n = new AbstractParser<PackageFragment>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public PackageFragment mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new PackageFragment(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178286d;

        /* JADX INFO: renamed from: f */
        private int f178287f;

        /* JADX INFO: renamed from: g */
        private StringTable f178288g;

        /* JADX INFO: renamed from: h */
        private QualifiedNameTable f178289h;

        /* JADX INFO: renamed from: i */
        private Package f178290i;

        /* JADX INFO: renamed from: j */
        private List f178291j;

        /* JADX INFO: renamed from: k */
        private byte f178292k;

        /* JADX INFO: renamed from: l */
        private int f178293l;

        /* JADX INFO: loaded from: classes5.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<PackageFragment, Builder> implements PackageFragmentOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178294f;

            /* JADX INFO: renamed from: g */
            private StringTable f178295g = StringTable.m155000r();

            /* JADX INFO: renamed from: h */
            private QualifiedNameTable f178296h = QualifiedNameTable.m154948r();

            /* JADX INFO: renamed from: i */
            private Package f178297i = Package.m154792H();

            /* JADX INFO: renamed from: j */
            private List f178298j = Collections.emptyList();

            private Builder() {
                m154858w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m154856u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m154857v() {
                if ((this.f178294f & 8) != 8) {
                    this.f178298j = new ArrayList(this.f178298j);
                    this.f178294f |= 8;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m154858w() {
            }

            /* JADX INFO: renamed from: A */
            public Builder m154859A(QualifiedNameTable qualifiedNameTable) {
                if ((this.f178294f & 2) != 2 || this.f178296h == QualifiedNameTable.m154948r()) {
                    this.f178296h = qualifiedNameTable;
                } else {
                    this.f178296h = QualifiedNameTable.m154951w(this.f178296h).mo154316h(qualifiedNameTable).m154962n();
                }
                this.f178294f |= 2;
                return this;
            }

            /* JADX INFO: renamed from: B */
            public Builder m154860B(StringTable stringTable) {
                if ((this.f178294f & 1) != 1 || this.f178295g == StringTable.m155000r()) {
                    this.f178295g = stringTable;
                } else {
                    this.f178295g = StringTable.m155003w(this.f178295g).mo154316h(stringTable).m155014n();
                }
                this.f178294f |= 1;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public PackageFragment build() {
                PackageFragment packageFragmentM154862s = m154862s();
                if (packageFragmentM154862s.isInitialized()) {
                    return packageFragmentM154862s;
                }
                throw AbstractMessageLite.Builder.m155717d(packageFragmentM154862s);
            }

            /* JADX INFO: renamed from: s */
            public PackageFragment m154862s() {
                PackageFragment packageFragment = new PackageFragment(this);
                int i3 = this.f178294f;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                packageFragment.f178288g = this.f178295g;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                packageFragment.f178289h = this.f178296h;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                packageFragment.f178290i = this.f178297i;
                if ((this.f178294f & 8) == 8) {
                    this.f178298j = Collections.unmodifiableList(this.f178298j);
                    this.f178294f &= -9;
                }
                packageFragment.f178291j = this.f178298j;
                packageFragment.f178287f = i4;
                return packageFragment;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154856u().mo154316h(m154862s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(PackageFragment packageFragment) {
                if (packageFragment == PackageFragment.m154834H()) {
                    return this;
                }
                if (packageFragment.m154851O()) {
                    m154860B(packageFragment.m154848L());
                }
                if (packageFragment.m154850N()) {
                    m154859A(packageFragment.m154847K());
                }
                if (packageFragment.m154849M()) {
                    m154866z(packageFragment.m154846J());
                }
                if (!packageFragment.f178291j.isEmpty()) {
                    if (this.f178298j.isEmpty()) {
                        this.f178298j = packageFragment.f178291j;
                        this.f178294f &= -9;
                    } else {
                        m154857v();
                        this.f178298j.addAll(packageFragment.f178291j);
                    }
                }
                m155927p(packageFragment);
                m155923i(m155922f().m155741b(packageFragment.f178286d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                PackageFragment packageFragment = null;
                try {
                    try {
                        PackageFragment packageFragment2 = (PackageFragment) PackageFragment.f178285n.mo154293d(codedInputStream, extensionRegistryLite);
                        if (packageFragment2 != null) {
                            mo154316h(packageFragment2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        PackageFragment packageFragment3 = (PackageFragment) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            packageFragment = packageFragment3;
                            if (packageFragment != null) {
                                mo154316h(packageFragment);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (packageFragment != null) {
                        mo154316h(packageFragment);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: z */
            public Builder m154866z(Package r4) {
                if ((this.f178294f & 4) != 4 || this.f178297i == Package.m154792H()) {
                    this.f178297i = r4;
                } else {
                    this.f178297i = Package.m154795Y(this.f178297i).mo154316h(r4).m154827s();
                }
                this.f178294f |= 4;
                return this;
            }
        }

        static {
            PackageFragment packageFragment = new PackageFragment(true);
            f178284m = packageFragment;
            packageFragment.m154835P();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PackageFragment(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178292k = (byte) -1;
            this.f178293l = -1;
            m154835P();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            char c3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 10) {
                                StringTable.Builder builder = (this.f178287f & 1) == 1 ? this.f178288g.toBuilder() : null;
                                StringTable stringTable = (StringTable) codedInputStream.m155800u(StringTable.f178363i, extensionRegistryLite);
                                this.f178288g = stringTable;
                                if (builder != null) {
                                    builder.mo154316h(stringTable);
                                    this.f178288g = builder.m155014n();
                                }
                                this.f178287f |= 1;
                            } else if (iM155779K == 18) {
                                QualifiedNameTable.Builder builder2 = (this.f178287f & 2) == 2 ? this.f178289h.toBuilder() : null;
                                QualifiedNameTable qualifiedNameTable = (QualifiedNameTable) codedInputStream.m155800u(QualifiedNameTable.f178336i, extensionRegistryLite);
                                this.f178289h = qualifiedNameTable;
                                if (builder2 != null) {
                                    builder2.mo154316h(qualifiedNameTable);
                                    this.f178289h = builder2.m154962n();
                                }
                                this.f178287f |= 2;
                            } else if (iM155779K == 26) {
                                Package.Builder builder3 = (this.f178287f & 4) == 4 ? this.f178290i.toBuilder() : null;
                                Package r6 = (Package) codedInputStream.m155800u(Package.f178268o, extensionRegistryLite);
                                this.f178290i = r6;
                                if (builder3 != null) {
                                    builder3.mo154316h(r6);
                                    this.f178290i = builder3.m154827s();
                                }
                                this.f178287f |= 4;
                            } else if (iM155779K == 34) {
                                if ((c3 & '\b') != 8) {
                                    this.f178291j = new ArrayList();
                                    c3 = '\b';
                                }
                                this.f178291j.add(codedInputStream.m155800u(Class.f178063N, extensionRegistryLite));
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        if ((c3 & '\b') == 8) {
                            this.f178291j = Collections.unmodifiableList(this.f178291j);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178286d = outputM155739p.m155758e();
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
            if ((c3 & '\b') == 8) {
                this.f178291j = Collections.unmodifiableList(this.f178291j);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178286d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private PackageFragment(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178292k = (byte) -1;
            this.f178293l = -1;
            this.f178286d = extendableBuilder.m155922f();
        }

        private PackageFragment(boolean z2) {
            this.f178292k = (byte) -1;
            this.f178293l = -1;
            this.f178286d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: H */
        public static PackageFragment m154834H() {
            return f178284m;
        }

        /* JADX INFO: renamed from: P */
        private void m154835P() {
            this.f178288g = StringTable.m155000r();
            this.f178289h = QualifiedNameTable.m154948r();
            this.f178290i = Package.m154792H();
            this.f178291j = Collections.emptyList();
        }

        /* JADX INFO: renamed from: Q */
        public static Builder m154836Q() {
            return Builder.m154856u();
        }

        /* JADX INFO: renamed from: R */
        public static Builder m154837R(PackageFragment packageFragment) {
            return m154836Q().mo154316h(packageFragment);
        }

        /* JADX INFO: renamed from: T */
        public static PackageFragment m154838T(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PackageFragment) f178285n.mo155721b(inputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: E */
        public Class m154842E(int i3) {
            return (Class) this.f178291j.get(i3);
        }

        /* JADX INFO: renamed from: F */
        public int m154843F() {
            return this.f178291j.size();
        }

        /* JADX INFO: renamed from: G */
        public List m154844G() {
            return this.f178291j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public PackageFragment getDefaultInstanceForType() {
            return f178284m;
        }

        /* JADX INFO: renamed from: J */
        public Package m154846J() {
            return this.f178290i;
        }

        /* JADX INFO: renamed from: K */
        public QualifiedNameTable m154847K() {
            return this.f178289h;
        }

        /* JADX INFO: renamed from: L */
        public StringTable m154848L() {
            return this.f178288g;
        }

        /* JADX INFO: renamed from: M */
        public boolean m154849M() {
            return (this.f178287f & 4) == 4;
        }

        /* JADX INFO: renamed from: N */
        public boolean m154850N() {
            return (this.f178287f & 2) == 2;
        }

        /* JADX INFO: renamed from: O */
        public boolean m154851O() {
            return (this.f178287f & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154836Q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154837R(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178287f & 1) == 1) {
                codedOutputStream.m155860d0(1, this.f178288g);
            }
            if ((this.f178287f & 2) == 2) {
                codedOutputStream.m155860d0(2, this.f178289h);
            }
            if ((this.f178287f & 4) == 4) {
                codedOutputStream.m155860d0(3, this.f178290i);
            }
            for (int i3 = 0; i3 < this.f178291j.size(); i3++) {
                codedOutputStream.m155860d0(4, (MessageLite) this.f178291j.get(i3));
            }
            extensionWriterM155936v.m155937a(200, codedOutputStream);
            codedOutputStream.m155865i0(this.f178286d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178285n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178293l;
            if (i3 != -1) {
                return i3;
            }
            int iM155833s = (this.f178287f & 1) == 1 ? CodedOutputStream.m155833s(1, this.f178288g) : 0;
            if ((this.f178287f & 2) == 2) {
                iM155833s += CodedOutputStream.m155833s(2, this.f178289h);
            }
            if ((this.f178287f & 4) == 4) {
                iM155833s += CodedOutputStream.m155833s(3, this.f178290i);
            }
            for (int i4 = 0; i4 < this.f178291j.size(); i4++) {
                iM155833s += CodedOutputStream.m155833s(4, (MessageLite) this.f178291j.get(i4));
            }
            int iM155931q = iM155833s + m155931q() + this.f178286d.size();
            this.f178293l = iM155931q;
            return iM155931q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178292k;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (m154850N() && !m154847K().isInitialized()) {
                this.f178292k = (byte) 0;
                return false;
            }
            if (m154849M() && !m154846J().isInitialized()) {
                this.f178292k = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m154843F(); i3++) {
                if (!m154842E(i3).isInitialized()) {
                    this.f178292k = (byte) 0;
                    return false;
                }
            }
            if (m155930p()) {
                this.f178292k = (byte) 1;
                return true;
            }
            this.f178292k = (byte) 0;
            return false;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface PackageFragmentOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface PackageOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Property extends GeneratedMessageLite.ExtendableMessage<Property> implements PropertyOrBuilder {

        /* JADX INFO: renamed from: x */
        private static final Property f178299x;

        /* JADX INFO: renamed from: y */
        public static Parser f178300y = new AbstractParser<Property>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Property mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Property(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178301d;

        /* JADX INFO: renamed from: f */
        private int f178302f;

        /* JADX INFO: renamed from: g */
        private int f178303g;

        /* JADX INFO: renamed from: h */
        private int f178304h;

        /* JADX INFO: renamed from: i */
        private int f178305i;

        /* JADX INFO: renamed from: j */
        private Type f178306j;

        /* JADX INFO: renamed from: k */
        private int f178307k;

        /* JADX INFO: renamed from: l */
        private List f178308l;

        /* JADX INFO: renamed from: m */
        private Type f178309m;

        /* JADX INFO: renamed from: n */
        private int f178310n;

        /* JADX INFO: renamed from: o */
        private List f178311o;

        /* JADX INFO: renamed from: p */
        private List f178312p;

        /* JADX INFO: renamed from: q */
        private int f178313q;

        /* JADX INFO: renamed from: r */
        private ValueParameter f178314r;

        /* JADX INFO: renamed from: s */
        private int f178315s;

        /* JADX INFO: renamed from: t */
        private int f178316t;

        /* JADX INFO: renamed from: u */
        private List f178317u;

        /* JADX INFO: renamed from: v */
        private byte f178318v;

        /* JADX INFO: renamed from: w */
        private int f178319w;

        /* JADX INFO: loaded from: classes8.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Property, Builder> implements PropertyOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178320f;

            /* JADX INFO: renamed from: i */
            private int f178323i;

            /* JADX INFO: renamed from: k */
            private int f178325k;

            /* JADX INFO: renamed from: n */
            private int f178328n;

            /* JADX INFO: renamed from: r */
            private int f178332r;

            /* JADX INFO: renamed from: s */
            private int f178333s;

            /* JADX INFO: renamed from: g */
            private int f178321g = 518;

            /* JADX INFO: renamed from: h */
            private int f178322h = 2054;

            /* JADX INFO: renamed from: j */
            private Type f178324j = Type.m155032U();

            /* JADX INFO: renamed from: l */
            private List f178326l = Collections.emptyList();

            /* JADX INFO: renamed from: m */
            private Type f178327m = Type.m155032U();

            /* JADX INFO: renamed from: o */
            private List f178329o = Collections.emptyList();

            /* JADX INFO: renamed from: p */
            private List f178330p = Collections.emptyList();

            /* JADX INFO: renamed from: q */
            private ValueParameter f178331q = ValueParameter.m155262F();

            /* JADX INFO: renamed from: t */
            private List f178334t = Collections.emptyList();

            private Builder() {
                m154929z();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m154924u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m154925v() {
                if ((this.f178320f & 512) != 512) {
                    this.f178330p = new ArrayList(this.f178330p);
                    this.f178320f |= 512;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m154926w() {
                if ((this.f178320f & 256) != 256) {
                    this.f178329o = new ArrayList(this.f178329o);
                    this.f178320f |= 256;
                }
            }

            /* JADX INFO: renamed from: x */
            private void m154927x() {
                if ((this.f178320f & 32) != 32) {
                    this.f178326l = new ArrayList(this.f178326l);
                    this.f178320f |= 32;
                }
            }

            /* JADX INFO: renamed from: y */
            private void m154928y() {
                if ((this.f178320f & Segment.SIZE) != 8192) {
                    this.f178334t = new ArrayList(this.f178334t);
                    this.f178320f |= Segment.SIZE;
                }
            }

            /* JADX INFO: renamed from: z */
            private void m154929z() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Property property) {
                if (property == Property.m154884V()) {
                    return this;
                }
                if (property.m154911m0()) {
                    m154935F(property.m154897X());
                }
                if (property.m154914p0()) {
                    m154938I(property.m154900a0());
                }
                if (property.m154913o0()) {
                    m154937H(property.m154899Z());
                }
                if (property.m154917s0()) {
                    m154933D(property.m154903d0());
                }
                if (property.m154918t0()) {
                    m154940K(property.m154904e0());
                }
                if (!property.f178308l.isEmpty()) {
                    if (this.f178326l.isEmpty()) {
                        this.f178326l = property.f178308l;
                        this.f178320f &= -33;
                    } else {
                        m154927x();
                        this.f178326l.addAll(property.f178308l);
                    }
                }
                if (property.m154915q0()) {
                    m154932C(property.m154901b0());
                }
                if (property.m154916r0()) {
                    m154939J(property.m154902c0());
                }
                if (!property.f178311o.isEmpty()) {
                    if (this.f178329o.isEmpty()) {
                        this.f178329o = property.f178311o;
                        this.f178320f &= -257;
                    } else {
                        m154926w();
                        this.f178329o.addAll(property.f178311o);
                    }
                }
                if (!property.f178312p.isEmpty()) {
                    if (this.f178330p.isEmpty()) {
                        this.f178330p = property.f178312p;
                        this.f178320f &= -513;
                    } else {
                        m154925v();
                        this.f178330p.addAll(property.f178312p);
                    }
                }
                if (property.m154920v0()) {
                    m154934E(property.m154906g0());
                }
                if (property.m154912n0()) {
                    m154936G(property.m154898Y());
                }
                if (property.m154919u0()) {
                    m154941L(property.m154905f0());
                }
                if (!property.f178317u.isEmpty()) {
                    if (this.f178334t.isEmpty()) {
                        this.f178334t = property.f178317u;
                        this.f178320f &= -8193;
                    } else {
                        m154928y();
                        this.f178334t.addAll(property.f178317u);
                    }
                }
                m155927p(property);
                m155923i(m155922f().m155741b(property.f178301d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Property property = null;
                try {
                    try {
                        Property property2 = (Property) Property.f178300y.mo154293d(codedInputStream, extensionRegistryLite);
                        if (property2 != null) {
                            mo154316h(property2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Property property3 = (Property) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            property = property3;
                            if (property != null) {
                                mo154316h(property);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (property != null) {
                        mo154316h(property);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: C */
            public Builder m154932C(Type type) {
                if ((this.f178320f & 64) != 64 || this.f178327m == Type.m155032U()) {
                    this.f178327m = type;
                } else {
                    this.f178327m = Type.m155035w0(this.f178327m).mo154316h(type).m155120s();
                }
                this.f178320f |= 64;
                return this;
            }

            /* JADX INFO: renamed from: D */
            public Builder m154933D(Type type) {
                if ((this.f178320f & 8) != 8 || this.f178324j == Type.m155032U()) {
                    this.f178324j = type;
                } else {
                    this.f178324j = Type.m155035w0(this.f178324j).mo154316h(type).m155120s();
                }
                this.f178320f |= 8;
                return this;
            }

            /* JADX INFO: renamed from: E */
            public Builder m154934E(ValueParameter valueParameter) {
                if ((this.f178320f & 1024) != 1024 || this.f178331q == ValueParameter.m155262F()) {
                    this.f178331q = valueParameter;
                } else {
                    this.f178331q = ValueParameter.m155265V(this.f178331q).mo154316h(valueParameter).m155293s();
                }
                this.f178320f |= 1024;
                return this;
            }

            /* JADX INFO: renamed from: F */
            public Builder m154935F(int i3) {
                this.f178320f |= 1;
                this.f178321g = i3;
                return this;
            }

            /* JADX INFO: renamed from: G */
            public Builder m154936G(int i3) {
                this.f178320f |= C13781a.f101803n;
                this.f178332r = i3;
                return this;
            }

            /* JADX INFO: renamed from: H */
            public Builder m154937H(int i3) {
                this.f178320f |= 4;
                this.f178323i = i3;
                return this;
            }

            /* JADX INFO: renamed from: I */
            public Builder m154938I(int i3) {
                this.f178320f |= 2;
                this.f178322h = i3;
                return this;
            }

            /* JADX INFO: renamed from: J */
            public Builder m154939J(int i3) {
                this.f178320f |= 128;
                this.f178328n = i3;
                return this;
            }

            /* JADX INFO: renamed from: K */
            public Builder m154940K(int i3) {
                this.f178320f |= 16;
                this.f178325k = i3;
                return this;
            }

            /* JADX INFO: renamed from: L */
            public Builder m154941L(int i3) {
                this.f178320f |= 4096;
                this.f178333s = i3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Property build() {
                Property propertyM154943s = m154943s();
                if (propertyM154943s.isInitialized()) {
                    return propertyM154943s;
                }
                throw AbstractMessageLite.Builder.m155717d(propertyM154943s);
            }

            /* JADX INFO: renamed from: s */
            public Property m154943s() {
                Property property = new Property(this);
                int i3 = this.f178320f;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                property.f178303g = this.f178321g;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                property.f178304h = this.f178322h;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                property.f178305i = this.f178323i;
                if ((i3 & 8) == 8) {
                    i4 |= 8;
                }
                property.f178306j = this.f178324j;
                if ((i3 & 16) == 16) {
                    i4 |= 16;
                }
                property.f178307k = this.f178325k;
                if ((this.f178320f & 32) == 32) {
                    this.f178326l = Collections.unmodifiableList(this.f178326l);
                    this.f178320f &= -33;
                }
                property.f178308l = this.f178326l;
                if ((i3 & 64) == 64) {
                    i4 |= 32;
                }
                property.f178309m = this.f178327m;
                if ((i3 & 128) == 128) {
                    i4 |= 64;
                }
                property.f178310n = this.f178328n;
                if ((this.f178320f & 256) == 256) {
                    this.f178329o = Collections.unmodifiableList(this.f178329o);
                    this.f178320f &= -257;
                }
                property.f178311o = this.f178329o;
                if ((this.f178320f & 512) == 512) {
                    this.f178330p = Collections.unmodifiableList(this.f178330p);
                    this.f178320f &= -513;
                }
                property.f178312p = this.f178330p;
                if ((i3 & 1024) == 1024) {
                    i4 |= 128;
                }
                property.f178314r = this.f178331q;
                if ((i3 & C13781a.f101803n) == 2048) {
                    i4 |= 256;
                }
                property.f178315s = this.f178332r;
                if ((i3 & 4096) == 4096) {
                    i4 |= 512;
                }
                property.f178316t = this.f178333s;
                if ((this.f178320f & Segment.SIZE) == 8192) {
                    this.f178334t = Collections.unmodifiableList(this.f178334t);
                    this.f178320f &= -8193;
                }
                property.f178317u = this.f178334t;
                property.f178302f = i4;
                return property;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154924u().mo154316h(m154943s());
            }
        }

        static {
            Property property = new Property(true);
            f178299x = property;
            property.m154885w0();
        }

        private Property(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178313q = -1;
            this.f178318v = (byte) -1;
            this.f178319w = -1;
            m154885w0();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        switch (iM155779K) {
                            case 0:
                                break;
                            case 8:
                                this.f178302f |= 2;
                                this.f178304h = codedInputStream.m155798s();
                                continue;
                            case 16:
                                this.f178302f |= 4;
                                this.f178305i = codedInputStream.m155798s();
                                continue;
                            case 26:
                                Type.Builder builder = (this.f178302f & 8) == 8 ? this.f178306j.toBuilder() : null;
                                Type type = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178306j = type;
                                if (builder != null) {
                                    builder.mo154316h(type);
                                    this.f178306j = builder.m155120s();
                                }
                                this.f178302f |= 8;
                                continue;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                if ((i3 & 32) != 32) {
                                    this.f178308l = new ArrayList();
                                    i3 |= 32;
                                }
                                this.f178308l.add(codedInputStream.m155800u(TypeParameter.f178451q, extensionRegistryLite));
                                continue;
                            case 42:
                                Type.Builder builder2 = (this.f178302f & 32) == 32 ? this.f178309m.toBuilder() : null;
                                Type type2 = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178309m = type2;
                                if (builder2 != null) {
                                    builder2.mo154316h(type2);
                                    this.f178309m = builder2.m155120s();
                                }
                                this.f178302f |= 32;
                                continue;
                            case 50:
                                ValueParameter.Builder builder3 = (this.f178302f & 128) == 128 ? this.f178314r.toBuilder() : null;
                                ValueParameter valueParameter = (ValueParameter) codedInputStream.m155800u(ValueParameter.f178488p, extensionRegistryLite);
                                this.f178314r = valueParameter;
                                if (builder3 != null) {
                                    builder3.mo154316h(valueParameter);
                                    this.f178314r = builder3.m155293s();
                                }
                                this.f178302f |= 128;
                                continue;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                this.f178302f |= 256;
                                this.f178315s = codedInputStream.m155798s();
                                continue;
                            case 64:
                                this.f178302f |= 512;
                                this.f178316t = codedInputStream.m155798s();
                                continue;
                            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                this.f178302f |= 16;
                                this.f178307k = codedInputStream.m155798s();
                                continue;
                            case 80:
                                this.f178302f |= 64;
                                this.f178310n = codedInputStream.m155798s();
                                continue;
                            case 88:
                                this.f178302f |= 1;
                                this.f178303g = codedInputStream.m155798s();
                                continue;
                            case 98:
                                if ((i3 & 256) != 256) {
                                    this.f178311o = new ArrayList();
                                    i3 |= 256;
                                }
                                this.f178311o.add(codedInputStream.m155800u(Type.f178371x, extensionRegistryLite));
                                continue;
                            case 104:
                                if ((i3 & 512) != 512) {
                                    this.f178312p = new ArrayList();
                                    i3 |= 512;
                                }
                                this.f178312p.add(Integer.valueOf(codedInputStream.m155798s()));
                                continue;
                            case 106:
                                int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 512) != 512 && codedInputStream.m155786e() > 0) {
                                    this.f178312p = new ArrayList();
                                    i3 |= 512;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178312p.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j);
                                continue;
                            case 248:
                                if ((i3 & Segment.SIZE) != 8192) {
                                    this.f178317u = new ArrayList();
                                    i3 |= Segment.SIZE;
                                }
                                this.f178317u.add(Integer.valueOf(codedInputStream.m155798s()));
                                continue;
                            case IronSourceConstants.INTERSTITIAL_DAILY_CAPPED /* 250 */:
                                int iM155789j2 = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & Segment.SIZE) != 8192 && codedInputStream.m155786e() > 0) {
                                    this.f178317u = new ArrayList();
                                    i3 |= Segment.SIZE;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178317u.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j2);
                                continue;
                            default:
                                if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                    break;
                                }
                                break;
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.m155958j(this);
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if ((i3 & 32) == 32) {
                        this.f178308l = Collections.unmodifiableList(this.f178308l);
                    }
                    if ((i3 & 256) == 256) {
                        this.f178311o = Collections.unmodifiableList(this.f178311o);
                    }
                    if ((i3 & 512) == 512) {
                        this.f178312p = Collections.unmodifiableList(this.f178312p);
                    }
                    if ((i3 & Segment.SIZE) == 8192) {
                        this.f178317u = Collections.unmodifiableList(this.f178317u);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178301d = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if ((i3 & 32) == 32) {
                this.f178308l = Collections.unmodifiableList(this.f178308l);
            }
            if ((i3 & 256) == 256) {
                this.f178311o = Collections.unmodifiableList(this.f178311o);
            }
            if ((i3 & 512) == 512) {
                this.f178312p = Collections.unmodifiableList(this.f178312p);
            }
            if ((i3 & Segment.SIZE) == 8192) {
                this.f178317u = Collections.unmodifiableList(this.f178317u);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178301d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Property(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178313q = -1;
            this.f178318v = (byte) -1;
            this.f178319w = -1;
            this.f178301d = extendableBuilder.m155922f();
        }

        private Property(boolean z2) {
            this.f178313q = -1;
            this.f178318v = (byte) -1;
            this.f178319w = -1;
            this.f178301d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: V */
        public static Property m154884V() {
            return f178299x;
        }

        /* JADX INFO: renamed from: w0 */
        private void m154885w0() {
            this.f178303g = 518;
            this.f178304h = 2054;
            this.f178305i = 0;
            this.f178306j = Type.m155032U();
            this.f178307k = 0;
            this.f178308l = Collections.emptyList();
            this.f178309m = Type.m155032U();
            this.f178310n = 0;
            this.f178311o = Collections.emptyList();
            this.f178312p = Collections.emptyList();
            this.f178314r = ValueParameter.m155262F();
            this.f178315s = 0;
            this.f178316t = 0;
            this.f178317u = Collections.emptyList();
        }

        /* JADX INFO: renamed from: x0 */
        public static Builder m154887x0() {
            return Builder.m154924u();
        }

        /* JADX INFO: renamed from: y0 */
        public static Builder m154889y0(Property property) {
            return m154887x0().mo154316h(property);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154889y0(this);
        }

        /* JADX INFO: renamed from: R */
        public Type m154892R(int i3) {
            return (Type) this.f178311o.get(i3);
        }

        /* JADX INFO: renamed from: S */
        public int m154893S() {
            return this.f178311o.size();
        }

        /* JADX INFO: renamed from: T */
        public List m154894T() {
            return this.f178312p;
        }

        /* JADX INFO: renamed from: U */
        public List m154895U() {
            return this.f178311o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public Property getDefaultInstanceForType() {
            return f178299x;
        }

        /* JADX INFO: renamed from: X */
        public int m154897X() {
            return this.f178303g;
        }

        /* JADX INFO: renamed from: Y */
        public int m154898Y() {
            return this.f178315s;
        }

        /* JADX INFO: renamed from: Z */
        public int m154899Z() {
            return this.f178305i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178302f & 2) == 2) {
                codedOutputStream.m155857a0(1, this.f178304h);
            }
            if ((this.f178302f & 4) == 4) {
                codedOutputStream.m155857a0(2, this.f178305i);
            }
            if ((this.f178302f & 8) == 8) {
                codedOutputStream.m155860d0(3, this.f178306j);
            }
            for (int i3 = 0; i3 < this.f178308l.size(); i3++) {
                codedOutputStream.m155860d0(4, (MessageLite) this.f178308l.get(i3));
            }
            if ((this.f178302f & 32) == 32) {
                codedOutputStream.m155860d0(5, this.f178309m);
            }
            if ((this.f178302f & 128) == 128) {
                codedOutputStream.m155860d0(6, this.f178314r);
            }
            if ((this.f178302f & 256) == 256) {
                codedOutputStream.m155857a0(7, this.f178315s);
            }
            if ((this.f178302f & 512) == 512) {
                codedOutputStream.m155857a0(8, this.f178316t);
            }
            if ((this.f178302f & 16) == 16) {
                codedOutputStream.m155857a0(9, this.f178307k);
            }
            if ((this.f178302f & 64) == 64) {
                codedOutputStream.m155857a0(10, this.f178310n);
            }
            if ((this.f178302f & 1) == 1) {
                codedOutputStream.m155857a0(11, this.f178303g);
            }
            for (int i4 = 0; i4 < this.f178311o.size(); i4++) {
                codedOutputStream.m155860d0(12, (MessageLite) this.f178311o.get(i4));
            }
            if (m154894T().size() > 0) {
                codedOutputStream.m155871o0(106);
                codedOutputStream.m155871o0(this.f178313q);
            }
            for (int i5 = 0; i5 < this.f178312p.size(); i5++) {
                codedOutputStream.m155858b0(((Integer) this.f178312p.get(i5)).intValue());
            }
            for (int i6 = 0; i6 < this.f178317u.size(); i6++) {
                codedOutputStream.m155857a0(31, ((Integer) this.f178317u.get(i6)).intValue());
            }
            extensionWriterM155936v.m155937a(19000, codedOutputStream);
            codedOutputStream.m155865i0(this.f178301d);
        }

        /* JADX INFO: renamed from: a0 */
        public int m154900a0() {
            return this.f178304h;
        }

        /* JADX INFO: renamed from: b0 */
        public Type m154901b0() {
            return this.f178309m;
        }

        /* JADX INFO: renamed from: c0 */
        public int m154902c0() {
            return this.f178310n;
        }

        /* JADX INFO: renamed from: d0 */
        public Type m154903d0() {
            return this.f178306j;
        }

        /* JADX INFO: renamed from: e0 */
        public int m154904e0() {
            return this.f178307k;
        }

        /* JADX INFO: renamed from: f0 */
        public int m154905f0() {
            return this.f178316t;
        }

        /* JADX INFO: renamed from: g0 */
        public ValueParameter m154906g0() {
            return this.f178314r;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178300y;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178319w;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178302f & 2) == 2 ? CodedOutputStream.m155829o(1, this.f178304h) : 0;
            if ((this.f178302f & 4) == 4) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178305i);
            }
            if ((this.f178302f & 8) == 8) {
                iM155829o += CodedOutputStream.m155833s(3, this.f178306j);
            }
            for (int i4 = 0; i4 < this.f178308l.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(4, (MessageLite) this.f178308l.get(i4));
            }
            if ((this.f178302f & 32) == 32) {
                iM155829o += CodedOutputStream.m155833s(5, this.f178309m);
            }
            if ((this.f178302f & 128) == 128) {
                iM155829o += CodedOutputStream.m155833s(6, this.f178314r);
            }
            if ((this.f178302f & 256) == 256) {
                iM155829o += CodedOutputStream.m155829o(7, this.f178315s);
            }
            if ((this.f178302f & 512) == 512) {
                iM155829o += CodedOutputStream.m155829o(8, this.f178316t);
            }
            if ((this.f178302f & 16) == 16) {
                iM155829o += CodedOutputStream.m155829o(9, this.f178307k);
            }
            if ((this.f178302f & 64) == 64) {
                iM155829o += CodedOutputStream.m155829o(10, this.f178310n);
            }
            if ((this.f178302f & 1) == 1) {
                iM155829o += CodedOutputStream.m155829o(11, this.f178303g);
            }
            for (int i5 = 0; i5 < this.f178311o.size(); i5++) {
                iM155829o += CodedOutputStream.m155833s(12, (MessageLite) this.f178311o.get(i5));
            }
            int iM155830p = 0;
            for (int i6 = 0; i6 < this.f178312p.size(); i6++) {
                iM155830p += CodedOutputStream.m155830p(((Integer) this.f178312p.get(i6)).intValue());
            }
            int iM155830p2 = iM155829o + iM155830p;
            if (!m154894T().isEmpty()) {
                iM155830p2 = iM155830p2 + 1 + CodedOutputStream.m155830p(iM155830p);
            }
            this.f178313q = iM155830p;
            int iM155830p3 = 0;
            for (int i7 = 0; i7 < this.f178317u.size(); i7++) {
                iM155830p3 += CodedOutputStream.m155830p(((Integer) this.f178317u.get(i7)).intValue());
            }
            int size = iM155830p2 + iM155830p3 + (m154910l0().size() * 2) + m155931q() + this.f178301d.size();
            this.f178319w = size;
            return size;
        }

        /* JADX INFO: renamed from: i0 */
        public TypeParameter m154907i0(int i3) {
            return (TypeParameter) this.f178308l.get(i3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178318v;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (!m154913o0()) {
                this.f178318v = (byte) 0;
                return false;
            }
            if (m154917s0() && !m154903d0().isInitialized()) {
                this.f178318v = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m154908j0(); i3++) {
                if (!m154907i0(i3).isInitialized()) {
                    this.f178318v = (byte) 0;
                    return false;
                }
            }
            if (m154915q0() && !m154901b0().isInitialized()) {
                this.f178318v = (byte) 0;
                return false;
            }
            for (int i4 = 0; i4 < m154893S(); i4++) {
                if (!m154892R(i4).isInitialized()) {
                    this.f178318v = (byte) 0;
                    return false;
                }
            }
            if (m154920v0() && !m154906g0().isInitialized()) {
                this.f178318v = (byte) 0;
                return false;
            }
            if (m155930p()) {
                this.f178318v = (byte) 1;
                return true;
            }
            this.f178318v = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: j0 */
        public int m154908j0() {
            return this.f178308l.size();
        }

        /* JADX INFO: renamed from: k0 */
        public List m154909k0() {
            return this.f178308l;
        }

        /* JADX INFO: renamed from: l0 */
        public List m154910l0() {
            return this.f178317u;
        }

        /* JADX INFO: renamed from: m0 */
        public boolean m154911m0() {
            return (this.f178302f & 1) == 1;
        }

        /* JADX INFO: renamed from: n0 */
        public boolean m154912n0() {
            return (this.f178302f & 256) == 256;
        }

        /* JADX INFO: renamed from: o0 */
        public boolean m154913o0() {
            return (this.f178302f & 4) == 4;
        }

        /* JADX INFO: renamed from: p0 */
        public boolean m154914p0() {
            return (this.f178302f & 2) == 2;
        }

        /* JADX INFO: renamed from: q0 */
        public boolean m154915q0() {
            return (this.f178302f & 32) == 32;
        }

        /* JADX INFO: renamed from: r0 */
        public boolean m154916r0() {
            return (this.f178302f & 64) == 64;
        }

        /* JADX INFO: renamed from: s0 */
        public boolean m154917s0() {
            return (this.f178302f & 8) == 8;
        }

        /* JADX INFO: renamed from: t0 */
        public boolean m154918t0() {
            return (this.f178302f & 16) == 16;
        }

        /* JADX INFO: renamed from: u0 */
        public boolean m154919u0() {
            return (this.f178302f & 512) == 512;
        }

        /* JADX INFO: renamed from: v0 */
        public boolean m154920v0() {
            return (this.f178302f & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154887x0();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface PropertyOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class QualifiedNameTable extends GeneratedMessageLite implements QualifiedNameTableOrBuilder {

        /* JADX INFO: renamed from: h */
        private static final QualifiedNameTable f178335h;

        /* JADX INFO: renamed from: i */
        public static Parser f178336i = new AbstractParser<QualifiedNameTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new QualifiedNameTable(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178337c;

        /* JADX INFO: renamed from: d */
        private List f178338d;

        /* JADX INFO: renamed from: f */
        private byte f178339f;

        /* JADX INFO: renamed from: g */
        private int f178340g;

        public static final class Builder extends GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements QualifiedNameTableOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178341c;

            /* JADX INFO: renamed from: d */
            private List f178342d = Collections.emptyList();

            private Builder() {
                m154960r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m154958p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m154959q() {
                if ((this.f178341c & 1) != 1) {
                    this.f178342d = new ArrayList(this.f178342d);
                    this.f178341c |= 1;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m154960r() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable build() {
                QualifiedNameTable qualifiedNameTableM154962n = m154962n();
                if (qualifiedNameTableM154962n.isInitialized()) {
                    return qualifiedNameTableM154962n;
                }
                throw AbstractMessageLite.Builder.m155717d(qualifiedNameTableM154962n);
            }

            /* JADX INFO: renamed from: n */
            public QualifiedNameTable m154962n() {
                QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(this);
                if ((this.f178341c & 1) == 1) {
                    this.f178342d = Collections.unmodifiableList(this.f178342d);
                    this.f178341c &= -2;
                }
                qualifiedNameTable.f178338d = this.f178342d;
                return qualifiedNameTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m154958p().mo154316h(m154962n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(QualifiedNameTable qualifiedNameTable) {
                if (qualifiedNameTable == QualifiedNameTable.m154948r()) {
                    return this;
                }
                if (!qualifiedNameTable.f178338d.isEmpty()) {
                    if (this.f178342d.isEmpty()) {
                        this.f178342d = qualifiedNameTable.f178338d;
                        this.f178341c &= -2;
                    } else {
                        m154959q();
                        this.f178342d.addAll(qualifiedNameTable.f178338d);
                    }
                }
                m155923i(m155922f().m155741b(qualifiedNameTable.f178337c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                QualifiedNameTable qualifiedNameTable = null;
                try {
                    try {
                        QualifiedNameTable qualifiedNameTable2 = (QualifiedNameTable) QualifiedNameTable.f178336i.mo154293d(codedInputStream, extensionRegistryLite);
                        if (qualifiedNameTable2 != null) {
                            mo154316h(qualifiedNameTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        QualifiedNameTable qualifiedNameTable3 = (QualifiedNameTable) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            qualifiedNameTable = qualifiedNameTable3;
                            if (qualifiedNameTable != null) {
                                mo154316h(qualifiedNameTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (qualifiedNameTable != null) {
                        mo154316h(qualifiedNameTable);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        public static final class QualifiedName extends GeneratedMessageLite implements QualifiedNameOrBuilder {

            /* JADX INFO: renamed from: k */
            private static final QualifiedName f178343k;

            /* JADX INFO: renamed from: l */
            public static Parser f178344l = new AbstractParser<QualifiedName>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public QualifiedName mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new QualifiedName(codedInputStream, extensionRegistryLite);
                }
            };

            /* JADX INFO: renamed from: c */
            private final ByteString f178345c;

            /* JADX INFO: renamed from: d */
            private int f178346d;

            /* JADX INFO: renamed from: f */
            private int f178347f;

            /* JADX INFO: renamed from: g */
            private int f178348g;

            /* JADX INFO: renamed from: h */
            private Kind f178349h;

            /* JADX INFO: renamed from: i */
            private byte f178350i;

            /* JADX INFO: renamed from: j */
            private int f178351j;

            /* JADX INFO: loaded from: classes12.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<QualifiedName, Builder> implements QualifiedNameOrBuilder {

                /* JADX INFO: renamed from: c */
                private int f178352c;

                /* JADX INFO: renamed from: f */
                private int f178354f;

                /* JADX INFO: renamed from: d */
                private int f178353d = -1;

                /* JADX INFO: renamed from: g */
                private Kind f178355g = Kind.PACKAGE;

                private Builder() {
                    m154986q();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: p */
                public static Builder m154985p() {
                    return new Builder();
                }

                /* JADX INFO: renamed from: q */
                private void m154986q() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public QualifiedName build() {
                    QualifiedName qualifiedNameM154988n = m154988n();
                    if (qualifiedNameM154988n.isInitialized()) {
                        return qualifiedNameM154988n;
                    }
                    throw AbstractMessageLite.Builder.m155717d(qualifiedNameM154988n);
                }

                /* JADX INFO: renamed from: n */
                public QualifiedName m154988n() {
                    QualifiedName qualifiedName = new QualifiedName(this);
                    int i3 = this.f178352c;
                    int i4 = (i3 & 1) != 1 ? 0 : 1;
                    qualifiedName.f178347f = this.f178353d;
                    if ((i3 & 2) == 2) {
                        i4 |= 2;
                    }
                    qualifiedName.f178348g = this.f178354f;
                    if ((i3 & 4) == 4) {
                        i4 |= 4;
                    }
                    qualifiedName.f178349h = this.f178355g;
                    qualifiedName.f178346d = i4;
                    return qualifiedName;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public Builder mo154532n() {
                    return m154985p().mo154316h(m154988n());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
                public Builder mo154316h(QualifiedName qualifiedName) {
                    if (qualifiedName == QualifiedName.m154974t()) {
                        return this;
                    }
                    if (qualifiedName.m154981y()) {
                        m154993u(qualifiedName.m154978v());
                    }
                    if (qualifiedName.m154982z()) {
                        m154994v(qualifiedName.m154979w());
                    }
                    if (qualifiedName.m154980x()) {
                        m154992t(qualifiedName.m154977u());
                    }
                    m155923i(m155922f().m155741b(qualifiedName.f178345c));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
                public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    QualifiedName qualifiedName = null;
                    try {
                        try {
                            QualifiedName qualifiedName2 = (QualifiedName) QualifiedName.f178344l.mo154293d(codedInputStream, extensionRegistryLite);
                            if (qualifiedName2 != null) {
                                mo154316h(qualifiedName2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e3) {
                            QualifiedName qualifiedName3 = (QualifiedName) e3.m155957a();
                            try {
                                throw e3;
                            } catch (Throwable th) {
                                th = th;
                                qualifiedName = qualifiedName3;
                                if (qualifiedName != null) {
                                    mo154316h(qualifiedName);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (qualifiedName != null) {
                            mo154316h(qualifiedName);
                        }
                        throw th;
                    }
                }

                /* JADX INFO: renamed from: t */
                public Builder m154992t(Kind kind) {
                    kind.getClass();
                    this.f178352c |= 4;
                    this.f178355g = kind;
                    return this;
                }

                /* JADX INFO: renamed from: u */
                public Builder m154993u(int i3) {
                    this.f178352c |= 1;
                    this.f178353d = i3;
                    return this;
                }

                /* JADX INFO: renamed from: v */
                public Builder m154994v(int i3) {
                    this.f178352c |= 2;
                    this.f178354f = i3;
                    return this;
                }
            }

            public enum Kind implements Internal.EnumLite {
                CLASS(0, 0),
                PACKAGE(1, 1),
                LOCAL(2, 2);


                /* JADX INFO: renamed from: g */
                private static Internal.EnumLiteMap f178359g = new Internal.EnumLiteMap<Kind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Kind.1
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Kind findValueByNumber(int i3) {
                        return Kind.m154995a(i3);
                    }
                };

                /* JADX INFO: renamed from: b */
                private final int f178361b;

                Kind(int i3, int i4) {
                    this.f178361b = i4;
                }

                /* JADX INFO: renamed from: a */
                public static Kind m154995a(int i3) {
                    if (i3 == 0) {
                        return CLASS;
                    }
                    if (i3 == 1) {
                        return PACKAGE;
                    }
                    if (i3 != 2) {
                        return null;
                    }
                    return LOCAL;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f178361b;
                }
            }

            static {
                QualifiedName qualifiedName = new QualifiedName(true);
                f178343k = qualifiedName;
                qualifiedName.m154966A();
            }

            private QualifiedName(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f178350i = (byte) -1;
                this.f178351j = -1;
                m154966A();
                ByteString.Output outputM155739p = ByteString.m155739p();
                CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int iM155779K = codedInputStream.m155779K();
                                if (iM155779K != 0) {
                                    if (iM155779K == 8) {
                                        this.f178346d |= 1;
                                        this.f178347f = codedInputStream.m155798s();
                                    } else if (iM155779K == 16) {
                                        this.f178346d |= 2;
                                        this.f178348g = codedInputStream.m155798s();
                                    } else if (iM155779K == 24) {
                                        int iM155793n = codedInputStream.m155793n();
                                        Kind kindM154995a = Kind.m154995a(iM155793n);
                                        if (kindM154995a == null) {
                                            codedOutputStreamM155813J.m155871o0(iM155779K);
                                            codedOutputStreamM155813J.m155871o0(iM155793n);
                                        } else {
                                            this.f178346d |= 4;
                                            this.f178349h = kindM154995a;
                                        }
                                    } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e3) {
                                throw e3.m155958j(this);
                            }
                        } catch (IOException e4) {
                            throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                        }
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178345c = outputM155739p.m155758e();
                        }
                        mo155920g();
                        throw th;
                    }
                }
                try {
                    codedOutputStreamM155813J.m155841I();
                } catch (IOException unused2) {
                } finally {
                    this.f178345c = outputM155739p.m155758e();
                }
                mo155920g();
            }

            private QualifiedName(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f178350i = (byte) -1;
                this.f178351j = -1;
                this.f178345c = builder.m155922f();
            }

            private QualifiedName(boolean z2) {
                this.f178350i = (byte) -1;
                this.f178351j = -1;
                this.f178345c = ByteString.f178886b;
            }

            /* JADX INFO: renamed from: A */
            private void m154966A() {
                this.f178347f = -1;
                this.f178348g = 0;
                this.f178349h = Kind.PACKAGE;
            }

            /* JADX INFO: renamed from: B */
            public static Builder m154967B() {
                return Builder.m154985p();
            }

            /* JADX INFO: renamed from: C */
            public static Builder m154968C(QualifiedName qualifiedName) {
                return m154967B().mo154316h(qualifiedName);
            }

            /* JADX INFO: renamed from: t */
            public static QualifiedName m154974t() {
                return f178343k;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m154967B();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m154968C(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: a */
            public void mo154287a(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.f178346d & 1) == 1) {
                    codedOutputStream.m155857a0(1, this.f178347f);
                }
                if ((this.f178346d & 2) == 2) {
                    codedOutputStream.m155857a0(2, this.f178348g);
                }
                if ((this.f178346d & 4) == 4) {
                    codedOutputStream.m155849S(3, this.f178349h.getNumber());
                }
                codedOutputStream.m155865i0(this.f178345c);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f178344l;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i3 = this.f178351j;
                if (i3 != -1) {
                    return i3;
                }
                int iM155829o = (this.f178346d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178347f) : 0;
                if ((this.f178346d & 2) == 2) {
                    iM155829o += CodedOutputStream.m155829o(2, this.f178348g);
                }
                if ((this.f178346d & 4) == 4) {
                    iM155829o += CodedOutputStream.m155822h(3, this.f178349h.getNumber());
                }
                int size = iM155829o + this.f178345c.size();
                this.f178351j = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b3 = this.f178350i;
                if (b3 == 1) {
                    return true;
                }
                if (b3 == 0) {
                    return false;
                }
                if (m154982z()) {
                    this.f178350i = (byte) 1;
                    return true;
                }
                this.f178350i = (byte) 0;
                return false;
            }

            /* JADX INFO: renamed from: u */
            public Kind m154977u() {
                return this.f178349h;
            }

            /* JADX INFO: renamed from: v */
            public int m154978v() {
                return this.f178347f;
            }

            /* JADX INFO: renamed from: w */
            public int m154979w() {
                return this.f178348g;
            }

            /* JADX INFO: renamed from: x */
            public boolean m154980x() {
                return (this.f178346d & 4) == 4;
            }

            /* JADX INFO: renamed from: y */
            public boolean m154981y() {
                return (this.f178346d & 1) == 1;
            }

            /* JADX INFO: renamed from: z */
            public boolean m154982z() {
                return (this.f178346d & 2) == 2;
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        public interface QualifiedNameOrBuilder extends MessageLiteOrBuilder {
        }

        static {
            QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(true);
            f178335h = qualifiedNameTable;
            qualifiedNameTable.m154949u();
        }

        private QualifiedNameTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178339f = (byte) -1;
            this.f178340g = -1;
            m154949u();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 10) {
                                    if (!z3) {
                                        this.f178338d = new ArrayList();
                                        z3 = true;
                                    }
                                    this.f178338d.add(codedInputStream.m155800u(QualifiedName.f178344l, extensionRegistryLite));
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.m155958j(this);
                        }
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if (z3) {
                        this.f178338d = Collections.unmodifiableList(this.f178338d);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178337c = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if (z3) {
                this.f178338d = Collections.unmodifiableList(this.f178338d);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178337c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private QualifiedNameTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178339f = (byte) -1;
            this.f178340g = -1;
            this.f178337c = builder.m155922f();
        }

        private QualifiedNameTable(boolean z2) {
            this.f178339f = (byte) -1;
            this.f178340g = -1;
            this.f178337c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: r */
        public static QualifiedNameTable m154948r() {
            return f178335h;
        }

        /* JADX INFO: renamed from: u */
        private void m154949u() {
            this.f178338d = Collections.emptyList();
        }

        /* JADX INFO: renamed from: v */
        public static Builder m154950v() {
            return Builder.m154958p();
        }

        /* JADX INFO: renamed from: w */
        public static Builder m154951w(QualifiedNameTable qualifiedNameTable) {
            return m154950v().mo154316h(qualifiedNameTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i3 = 0; i3 < this.f178338d.size(); i3++) {
                codedOutputStream.m155860d0(1, (MessageLite) this.f178338d.get(i3));
            }
            codedOutputStream.m155865i0(this.f178337c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178336i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178340g;
            if (i3 != -1) {
                return i3;
            }
            int iM155833s = 0;
            for (int i4 = 0; i4 < this.f178338d.size(); i4++) {
                iM155833s += CodedOutputStream.m155833s(1, (MessageLite) this.f178338d.get(i4));
            }
            int size = iM155833s + this.f178337c.size();
            this.f178340g = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178339f;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            for (int i3 = 0; i3 < m154953t(); i3++) {
                if (!m154952s(i3).isInitialized()) {
                    this.f178339f = (byte) 0;
                    return false;
                }
            }
            this.f178339f = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: s */
        public QualifiedName m154952s(int i3) {
            return (QualifiedName) this.f178338d.get(i3);
        }

        /* JADX INFO: renamed from: t */
        public int m154953t() {
            return this.f178338d.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m154950v();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m154951w(this);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface QualifiedNameTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class StringTable extends GeneratedMessageLite implements StringTableOrBuilder {

        /* JADX INFO: renamed from: h */
        private static final StringTable f178362h;

        /* JADX INFO: renamed from: i */
        public static Parser f178363i = new AbstractParser<StringTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTable mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new StringTable(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178364c;

        /* JADX INFO: renamed from: d */
        private LazyStringList f178365d;

        /* JADX INFO: renamed from: f */
        private byte f178366f;

        /* JADX INFO: renamed from: g */
        private int f178367g;

        /* JADX INFO: loaded from: classes5.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StringTable, Builder> implements StringTableOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178368c;

            /* JADX INFO: renamed from: d */
            private LazyStringList f178369d = LazyStringArrayList.f178952c;

            private Builder() {
                m155012r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155010p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155011q() {
                if ((this.f178368c & 1) != 1) {
                    this.f178369d = new LazyStringArrayList(this.f178369d);
                    this.f178368c |= 1;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m155012r() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTable build() {
                StringTable stringTableM155014n = m155014n();
                if (stringTableM155014n.isInitialized()) {
                    return stringTableM155014n;
                }
                throw AbstractMessageLite.Builder.m155717d(stringTableM155014n);
            }

            /* JADX INFO: renamed from: n */
            public StringTable m155014n() {
                StringTable stringTable = new StringTable(this);
                if ((this.f178368c & 1) == 1) {
                    this.f178369d = this.f178369d.getUnmodifiableView();
                    this.f178368c &= -2;
                }
                stringTable.f178365d = this.f178369d;
                return stringTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155010p().mo154316h(m155014n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(StringTable stringTable) {
                if (stringTable == StringTable.m155000r()) {
                    return this;
                }
                if (!stringTable.f178365d.isEmpty()) {
                    if (this.f178369d.isEmpty()) {
                        this.f178369d = stringTable.f178365d;
                        this.f178368c &= -2;
                    } else {
                        m155011q();
                        this.f178369d.addAll(stringTable.f178365d);
                    }
                }
                m155923i(m155922f().m155741b(stringTable.f178364c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                StringTable stringTable = null;
                try {
                    try {
                        StringTable stringTable2 = (StringTable) StringTable.f178363i.mo154293d(codedInputStream, extensionRegistryLite);
                        if (stringTable2 != null) {
                            mo154316h(stringTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        StringTable stringTable3 = (StringTable) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            stringTable = stringTable3;
                            if (stringTable != null) {
                                mo154316h(stringTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (stringTable != null) {
                        mo154316h(stringTable);
                    }
                    throw th;
                }
            }
        }

        static {
            StringTable stringTable = new StringTable(true);
            f178362h = stringTable;
            stringTable.m155001u();
        }

        private StringTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178366f = (byte) -1;
            this.f178367g = -1;
            m155001u();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 10) {
                                    ByteString byteStringM155791l = codedInputStream.m155791l();
                                    if (!z3) {
                                        this.f178365d = new LazyStringArrayList();
                                        z3 = true;
                                    }
                                    this.f178365d.mo155971r1(byteStringM155791l);
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.m155958j(this);
                        }
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if (z3) {
                        this.f178365d = this.f178365d.getUnmodifiableView();
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178364c = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if (z3) {
                this.f178365d = this.f178365d.getUnmodifiableView();
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178364c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private StringTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178366f = (byte) -1;
            this.f178367g = -1;
            this.f178364c = builder.m155922f();
        }

        private StringTable(boolean z2) {
            this.f178366f = (byte) -1;
            this.f178367g = -1;
            this.f178364c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: r */
        public static StringTable m155000r() {
            return f178362h;
        }

        /* JADX INFO: renamed from: u */
        private void m155001u() {
            this.f178365d = LazyStringArrayList.f178952c;
        }

        /* JADX INFO: renamed from: v */
        public static Builder m155002v() {
            return Builder.m155010p();
        }

        /* JADX INFO: renamed from: w */
        public static Builder m155003w(StringTable stringTable) {
            return m155002v().mo154316h(stringTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i3 = 0; i3 < this.f178365d.size(); i3++) {
                codedOutputStream.m155845O(1, this.f178365d.getByteString(i3));
            }
            codedOutputStream.m155865i0(this.f178364c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178363i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178367g;
            if (i3 != -1) {
                return i3;
            }
            int iM155819e = 0;
            for (int i4 = 0; i4 < this.f178365d.size(); i4++) {
                iM155819e += CodedOutputStream.m155819e(this.f178365d.getByteString(i4));
            }
            int size = iM155819e + m155005t().size() + this.f178364c.size();
            this.f178367g = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178366f;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            this.f178366f = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: s */
        public String m155004s(int i3) {
            return this.f178365d.get(i3);
        }

        /* JADX INFO: renamed from: t */
        public ProtocolStringList m155005t() {
            return this.f178365d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155002v();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155003w(this);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface StringTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Type extends GeneratedMessageLite.ExtendableMessage<Type> implements TypeOrBuilder {

        /* JADX INFO: renamed from: w */
        private static final Type f178370w;

        /* JADX INFO: renamed from: x */
        public static Parser f178371x = new AbstractParser<Type>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public Type mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Type(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178372d;

        /* JADX INFO: renamed from: f */
        private int f178373f;

        /* JADX INFO: renamed from: g */
        private List f178374g;

        /* JADX INFO: renamed from: h */
        private boolean f178375h;

        /* JADX INFO: renamed from: i */
        private int f178376i;

        /* JADX INFO: renamed from: j */
        private Type f178377j;

        /* JADX INFO: renamed from: k */
        private int f178378k;

        /* JADX INFO: renamed from: l */
        private int f178379l;

        /* JADX INFO: renamed from: m */
        private int f178380m;

        /* JADX INFO: renamed from: n */
        private int f178381n;

        /* JADX INFO: renamed from: o */
        private int f178382o;

        /* JADX INFO: renamed from: p */
        private Type f178383p;

        /* JADX INFO: renamed from: q */
        private int f178384q;

        /* JADX INFO: renamed from: r */
        private Type f178385r;

        /* JADX INFO: renamed from: s */
        private int f178386s;

        /* JADX INFO: renamed from: t */
        private int f178387t;

        /* JADX INFO: renamed from: u */
        private byte f178388u;

        /* JADX INFO: renamed from: v */
        private int f178389v;

        /* JADX INFO: loaded from: classes7.dex */
        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* JADX INFO: renamed from: k */
            private static final Argument f178390k;

            /* JADX INFO: renamed from: l */
            public static Parser f178391l = new AbstractParser<Argument>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            };

            /* JADX INFO: renamed from: c */
            private final ByteString f178392c;

            /* JADX INFO: renamed from: d */
            private int f178393d;

            /* JADX INFO: renamed from: f */
            private Projection f178394f;

            /* JADX INFO: renamed from: g */
            private Type f178395g;

            /* JADX INFO: renamed from: h */
            private int f178396h;

            /* JADX INFO: renamed from: i */
            private byte f178397i;

            /* JADX INFO: renamed from: j */
            private int f178398j;

            /* JADX INFO: loaded from: classes14.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* JADX INFO: renamed from: c */
                private int f178399c;

                /* JADX INFO: renamed from: d */
                private Projection f178400d = Projection.INV;

                /* JADX INFO: renamed from: f */
                private Type f178401f = Type.m155032U();

                /* JADX INFO: renamed from: g */
                private int f178402g;

                private Builder() {
                    m155092q();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: p */
                public static Builder m155091p() {
                    return new Builder();
                }

                /* JADX INFO: renamed from: q */
                private void m155092q() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument build() {
                    Argument argumentM155094n = m155094n();
                    if (argumentM155094n.isInitialized()) {
                        return argumentM155094n;
                    }
                    throw AbstractMessageLite.Builder.m155717d(argumentM155094n);
                }

                /* JADX INFO: renamed from: n */
                public Argument m155094n() {
                    Argument argument = new Argument(this);
                    int i3 = this.f178399c;
                    int i4 = (i3 & 1) != 1 ? 0 : 1;
                    argument.f178394f = this.f178400d;
                    if ((i3 & 2) == 2) {
                        i4 |= 2;
                    }
                    argument.f178395g = this.f178401f;
                    if ((i3 & 4) == 4) {
                        i4 |= 4;
                    }
                    argument.f178396h = this.f178402g;
                    argument.f178393d = i4;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public Builder mo154532n() {
                    return m155091p().mo154316h(m155094n());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
                public Builder mo154316h(Argument argument) {
                    if (argument == Argument.m155080t()) {
                        return this;
                    }
                    if (argument.m155086x()) {
                        m155099u(argument.m155083u());
                    }
                    if (argument.m155087y()) {
                        m155098t(argument.m155084v());
                    }
                    if (argument.m155088z()) {
                        m155100v(argument.m155085w());
                    }
                    m155923i(m155922f().m155741b(argument.f178392c));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
                public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    Argument argument = null;
                    try {
                        try {
                            Argument argument2 = (Argument) Argument.f178391l.mo154293d(codedInputStream, extensionRegistryLite);
                            if (argument2 != null) {
                                mo154316h(argument2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e3) {
                            Argument argument3 = (Argument) e3.m155957a();
                            try {
                                throw e3;
                            } catch (Throwable th) {
                                th = th;
                                argument = argument3;
                                if (argument != null) {
                                    mo154316h(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (argument != null) {
                            mo154316h(argument);
                        }
                        throw th;
                    }
                }

                /* JADX INFO: renamed from: t */
                public Builder m155098t(Type type) {
                    if ((this.f178399c & 2) != 2 || this.f178401f == Type.m155032U()) {
                        this.f178401f = type;
                    } else {
                        this.f178401f = Type.m155035w0(this.f178401f).mo154316h(type).m155120s();
                    }
                    this.f178399c |= 2;
                    return this;
                }

                /* JADX INFO: renamed from: u */
                public Builder m155099u(Projection projection) {
                    projection.getClass();
                    this.f178399c |= 1;
                    this.f178400d = projection;
                    return this;
                }

                /* JADX INFO: renamed from: v */
                public Builder m155100v(int i3) {
                    this.f178399c |= 4;
                    this.f178402g = i3;
                    return this;
                }
            }

            /* JADX INFO: loaded from: classes6.dex */
            public enum Projection implements Internal.EnumLite {
                IN(0, 0),
                OUT(1, 1),
                INV(2, 2),
                STAR(3, 3);


                /* JADX INFO: renamed from: h */
                private static Internal.EnumLiteMap f178407h = new Internal.EnumLiteMap<Projection>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Projection.1
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Projection findValueByNumber(int i3) {
                        return Projection.m155101a(i3);
                    }
                };

                /* JADX INFO: renamed from: b */
                private final int f178409b;

                Projection(int i3, int i4) {
                    this.f178409b = i4;
                }

                /* JADX INFO: renamed from: a */
                public static Projection m155101a(int i3) {
                    if (i3 == 0) {
                        return IN;
                    }
                    if (i3 == 1) {
                        return OUT;
                    }
                    if (i3 == 2) {
                        return INV;
                    }
                    if (i3 != 3) {
                        return null;
                    }
                    return STAR;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f178409b;
                }
            }

            static {
                Argument argument = new Argument(true);
                f178390k = argument;
                argument.m155072A();
            }

            private Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.f178397i = (byte) -1;
                this.f178398j = -1;
                m155072A();
                ByteString.Output outputM155739p = ByteString.m155739p();
                CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int iM155779K = codedInputStream.m155779K();
                                if (iM155779K != 0) {
                                    if (iM155779K == 8) {
                                        int iM155793n = codedInputStream.m155793n();
                                        Projection projectionM155101a = Projection.m155101a(iM155793n);
                                        if (projectionM155101a == null) {
                                            codedOutputStreamM155813J.m155871o0(iM155779K);
                                            codedOutputStreamM155813J.m155871o0(iM155793n);
                                        } else {
                                            this.f178393d |= 1;
                                            this.f178394f = projectionM155101a;
                                        }
                                    } else if (iM155779K == 18) {
                                        Builder builder = (this.f178393d & 2) == 2 ? this.f178395g.toBuilder() : null;
                                        Type type = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                        this.f178395g = type;
                                        if (builder != null) {
                                            builder.mo154316h(type);
                                            this.f178395g = builder.m155120s();
                                        }
                                        this.f178393d |= 2;
                                    } else if (iM155779K == 24) {
                                        this.f178393d |= 4;
                                        this.f178396h = codedInputStream.m155798s();
                                    } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e3) {
                                throw e3.m155958j(this);
                            }
                        } catch (IOException e4) {
                            throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                        }
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178392c = outputM155739p.m155758e();
                        }
                        mo155920g();
                        throw th;
                    }
                }
                try {
                    codedOutputStreamM155813J.m155841I();
                } catch (IOException unused2) {
                } finally {
                    this.f178392c = outputM155739p.m155758e();
                }
                mo155920g();
            }

            private Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f178397i = (byte) -1;
                this.f178398j = -1;
                this.f178392c = builder.m155922f();
            }

            private Argument(boolean z2) {
                this.f178397i = (byte) -1;
                this.f178398j = -1;
                this.f178392c = ByteString.f178886b;
            }

            /* JADX INFO: renamed from: A */
            private void m155072A() {
                this.f178394f = Projection.INV;
                this.f178395g = Type.m155032U();
                this.f178396h = 0;
            }

            /* JADX INFO: renamed from: B */
            public static Builder m155073B() {
                return Builder.m155091p();
            }

            /* JADX INFO: renamed from: C */
            public static Builder m155074C(Argument argument) {
                return m155073B().mo154316h(argument);
            }

            /* JADX INFO: renamed from: t */
            public static Argument m155080t() {
                return f178390k;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m155073B();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m155074C(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* JADX INFO: renamed from: a */
            public void mo154287a(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.f178393d & 1) == 1) {
                    codedOutputStream.m155849S(1, this.f178394f.getNumber());
                }
                if ((this.f178393d & 2) == 2) {
                    codedOutputStream.m155860d0(2, this.f178395g);
                }
                if ((this.f178393d & 4) == 4) {
                    codedOutputStream.m155857a0(3, this.f178396h);
                }
                codedOutputStream.m155865i0(this.f178392c);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f178391l;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i3 = this.f178398j;
                if (i3 != -1) {
                    return i3;
                }
                int iM155822h = (this.f178393d & 1) == 1 ? CodedOutputStream.m155822h(1, this.f178394f.getNumber()) : 0;
                if ((this.f178393d & 2) == 2) {
                    iM155822h += CodedOutputStream.m155833s(2, this.f178395g);
                }
                if ((this.f178393d & 4) == 4) {
                    iM155822h += CodedOutputStream.m155829o(3, this.f178396h);
                }
                int size = iM155822h + this.f178392c.size();
                this.f178398j = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b3 = this.f178397i;
                if (b3 == 1) {
                    return true;
                }
                if (b3 == 0) {
                    return false;
                }
                if (!m155087y() || m155084v().isInitialized()) {
                    this.f178397i = (byte) 1;
                    return true;
                }
                this.f178397i = (byte) 0;
                return false;
            }

            /* JADX INFO: renamed from: u */
            public Projection m155083u() {
                return this.f178394f;
            }

            /* JADX INFO: renamed from: v */
            public Type m155084v() {
                return this.f178395g;
            }

            /* JADX INFO: renamed from: w */
            public int m155085w() {
                return this.f178396h;
            }

            /* JADX INFO: renamed from: x */
            public boolean m155086x() {
                return (this.f178393d & 1) == 1;
            }

            /* JADX INFO: renamed from: y */
            public boolean m155087y() {
                return (this.f178393d & 2) == 2;
            }

            /* JADX INFO: renamed from: z */
            public boolean m155088z() {
                return (this.f178393d & 4) == 4;
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        /* JADX INFO: loaded from: classes12.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Type, Builder> implements TypeOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178410f;

            /* JADX INFO: renamed from: h */
            private boolean f178412h;

            /* JADX INFO: renamed from: i */
            private int f178413i;

            /* JADX INFO: renamed from: k */
            private int f178415k;

            /* JADX INFO: renamed from: l */
            private int f178416l;

            /* JADX INFO: renamed from: m */
            private int f178417m;

            /* JADX INFO: renamed from: n */
            private int f178418n;

            /* JADX INFO: renamed from: o */
            private int f178419o;

            /* JADX INFO: renamed from: q */
            private int f178421q;

            /* JADX INFO: renamed from: s */
            private int f178423s;

            /* JADX INFO: renamed from: t */
            private int f178424t;

            /* JADX INFO: renamed from: g */
            private List f178411g = Collections.emptyList();

            /* JADX INFO: renamed from: j */
            private Type f178414j = Type.m155032U();

            /* JADX INFO: renamed from: p */
            private Type f178420p = Type.m155032U();

            /* JADX INFO: renamed from: r */
            private Type f178422r = Type.m155032U();

            private Builder() {
                m155106w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m155104u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m155105v() {
                if ((this.f178410f & 1) != 1) {
                    this.f178411g = new ArrayList(this.f178411g);
                    this.f178410f |= 1;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m155106w() {
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Type type = null;
                try {
                    try {
                        Type type2 = (Type) Type.f178371x.mo154293d(codedInputStream, extensionRegistryLite);
                        if (type2 != null) {
                            mo154316h(type2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        Type type3 = (Type) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            type = type3;
                            if (type != null) {
                                mo154316h(type);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (type != null) {
                        mo154316h(type);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: B */
            public Builder m155108B(Type type) {
                if ((this.f178410f & 512) != 512 || this.f178420p == Type.m155032U()) {
                    this.f178420p = type;
                } else {
                    this.f178420p = Type.m155035w0(this.f178420p).mo154316h(type).m155120s();
                }
                this.f178410f |= 512;
                return this;
            }

            /* JADX INFO: renamed from: C */
            public Builder m155109C(int i3) {
                this.f178410f |= 4096;
                this.f178423s = i3;
                return this;
            }

            /* JADX INFO: renamed from: D */
            public Builder m155110D(int i3) {
                this.f178410f |= 32;
                this.f178416l = i3;
                return this;
            }

            /* JADX INFO: renamed from: E */
            public Builder m155111E(int i3) {
                this.f178410f |= Segment.SIZE;
                this.f178424t = i3;
                return this;
            }

            /* JADX INFO: renamed from: F */
            public Builder m155112F(int i3) {
                this.f178410f |= 4;
                this.f178413i = i3;
                return this;
            }

            /* JADX INFO: renamed from: G */
            public Builder m155113G(int i3) {
                this.f178410f |= 16;
                this.f178415k = i3;
                return this;
            }

            /* JADX INFO: renamed from: H */
            public Builder m155114H(boolean z2) {
                this.f178410f |= 2;
                this.f178412h = z2;
                return this;
            }

            /* JADX INFO: renamed from: I */
            public Builder m155115I(int i3) {
                this.f178410f |= 1024;
                this.f178421q = i3;
                return this;
            }

            /* JADX INFO: renamed from: J */
            public Builder m155116J(int i3) {
                this.f178410f |= 256;
                this.f178419o = i3;
                return this;
            }

            /* JADX INFO: renamed from: K */
            public Builder m155117K(int i3) {
                this.f178410f |= 64;
                this.f178417m = i3;
                return this;
            }

            /* JADX INFO: renamed from: L */
            public Builder m155118L(int i3) {
                this.f178410f |= 128;
                this.f178418n = i3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Type build() {
                Type typeM155120s = m155120s();
                if (typeM155120s.isInitialized()) {
                    return typeM155120s;
                }
                throw AbstractMessageLite.Builder.m155717d(typeM155120s);
            }

            /* JADX INFO: renamed from: s */
            public Type m155120s() {
                Type type = new Type(this);
                int i3 = this.f178410f;
                if ((i3 & 1) == 1) {
                    this.f178411g = Collections.unmodifiableList(this.f178411g);
                    this.f178410f &= -2;
                }
                type.f178374g = this.f178411g;
                int i4 = (i3 & 2) != 2 ? 0 : 1;
                type.f178375h = this.f178412h;
                if ((i3 & 4) == 4) {
                    i4 |= 2;
                }
                type.f178376i = this.f178413i;
                if ((i3 & 8) == 8) {
                    i4 |= 4;
                }
                type.f178377j = this.f178414j;
                if ((i3 & 16) == 16) {
                    i4 |= 8;
                }
                type.f178378k = this.f178415k;
                if ((i3 & 32) == 32) {
                    i4 |= 16;
                }
                type.f178379l = this.f178416l;
                if ((i3 & 64) == 64) {
                    i4 |= 32;
                }
                type.f178380m = this.f178417m;
                if ((i3 & 128) == 128) {
                    i4 |= 64;
                }
                type.f178381n = this.f178418n;
                if ((i3 & 256) == 256) {
                    i4 |= 128;
                }
                type.f178382o = this.f178419o;
                if ((i3 & 512) == 512) {
                    i4 |= 256;
                }
                type.f178383p = this.f178420p;
                if ((i3 & 1024) == 1024) {
                    i4 |= 512;
                }
                type.f178384q = this.f178421q;
                if ((i3 & C13781a.f101803n) == 2048) {
                    i4 |= 1024;
                }
                type.f178385r = this.f178422r;
                if ((i3 & 4096) == 4096) {
                    i4 |= C13781a.f101803n;
                }
                type.f178386s = this.f178423s;
                if ((i3 & Segment.SIZE) == 8192) {
                    i4 |= 4096;
                }
                type.f178387t = this.f178424t;
                type.f178373f = i4;
                return type;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155104u().mo154316h(m155120s());
            }

            /* JADX INFO: renamed from: x */
            public Builder m155122x(Type type) {
                if ((this.f178410f & C13781a.f101803n) != 2048 || this.f178422r == Type.m155032U()) {
                    this.f178422r = type;
                } else {
                    this.f178422r = Type.m155035w0(this.f178422r).mo154316h(type).m155120s();
                }
                this.f178410f |= C13781a.f101803n;
                return this;
            }

            /* JADX INFO: renamed from: y */
            public Builder m155123y(Type type) {
                if ((this.f178410f & 8) != 8 || this.f178414j == Type.m155032U()) {
                    this.f178414j = type;
                } else {
                    this.f178414j = Type.m155035w0(this.f178414j).mo154316h(type).m155120s();
                }
                this.f178410f |= 8;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(Type type) {
                if (type == Type.m155032U()) {
                    return this;
                }
                if (!type.f178374g.isEmpty()) {
                    if (this.f178411g.isEmpty()) {
                        this.f178411g = type.f178374g;
                        this.f178410f &= -2;
                    } else {
                        m155105v();
                        this.f178411g.addAll(type.f178374g);
                    }
                }
                if (type.m155063o0()) {
                    m155114H(type.m155050a0());
                }
                if (type.m155060l0()) {
                    m155112F(type.m155047X());
                }
                if (type.m155061m0()) {
                    m155123y(type.m155048Y());
                }
                if (type.m155062n0()) {
                    m155113G(type.m155049Z());
                }
                if (type.m155058j0()) {
                    m155110D(type.m155044T());
                }
                if (type.m155067s0()) {
                    m155117K(type.m155054e0());
                }
                if (type.m155068t0()) {
                    m155118L(type.m155055f0());
                }
                if (type.m155066r0()) {
                    m155116J(type.m155053d0());
                }
                if (type.m155064p0()) {
                    m155108B(type.m155051b0());
                }
                if (type.m155065q0()) {
                    m155115I(type.m155052c0());
                }
                if (type.m155056g0()) {
                    m155122x(type.m155039O());
                }
                if (type.m155057i0()) {
                    m155109C(type.m155040P());
                }
                if (type.m155059k0()) {
                    m155111E(type.m155046W());
                }
                m155927p(type);
                m155923i(m155922f().m155741b(type.f178372d));
                return this;
            }
        }

        static {
            Type type = new Type(true);
            f178370w = type;
            type.m155033u0();
        }

        private Type(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder;
            this.f178388u = (byte) -1;
            this.f178389v = -1;
            m155033u0();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            switch (iM155779K) {
                                case 0:
                                    break;
                                case 8:
                                    this.f178373f |= 4096;
                                    this.f178387t = codedInputStream.m155798s();
                                    continue;
                                case 18:
                                    if (!z3) {
                                        this.f178374g = new ArrayList();
                                        z3 = true;
                                    }
                                    this.f178374g.add(codedInputStream.m155800u(Argument.f178391l, extensionRegistryLite));
                                    continue;
                                case 24:
                                    this.f178373f |= 1;
                                    this.f178375h = codedInputStream.m155790k();
                                    continue;
                                case 32:
                                    this.f178373f |= 2;
                                    this.f178376i = codedInputStream.m155798s();
                                    continue;
                                case 42:
                                    builder = (this.f178373f & 4) == 4 ? this.f178377j.toBuilder() : null;
                                    Type type = (Type) codedInputStream.m155800u(f178371x, extensionRegistryLite);
                                    this.f178377j = type;
                                    if (builder != null) {
                                        builder.mo154316h(type);
                                        this.f178377j = builder.m155120s();
                                    }
                                    this.f178373f |= 4;
                                    continue;
                                case 48:
                                    this.f178373f |= 16;
                                    this.f178379l = codedInputStream.m155798s();
                                    continue;
                                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                    this.f178373f |= 32;
                                    this.f178380m = codedInputStream.m155798s();
                                    continue;
                                case 64:
                                    this.f178373f |= 8;
                                    this.f178378k = codedInputStream.m155798s();
                                    continue;
                                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                    this.f178373f |= 64;
                                    this.f178381n = codedInputStream.m155798s();
                                    continue;
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                    builder = (this.f178373f & 256) == 256 ? this.f178383p.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.m155800u(f178371x, extensionRegistryLite);
                                    this.f178383p = type2;
                                    if (builder != null) {
                                        builder.mo154316h(type2);
                                        this.f178383p = builder.m155120s();
                                    }
                                    this.f178373f |= 256;
                                    continue;
                                case 88:
                                    this.f178373f |= 512;
                                    this.f178384q = codedInputStream.m155798s();
                                    continue;
                                case 96:
                                    this.f178373f |= 128;
                                    this.f178382o = codedInputStream.m155798s();
                                    continue;
                                case 106:
                                    builder = (this.f178373f & 1024) == 1024 ? this.f178385r.toBuilder() : null;
                                    Type type3 = (Type) codedInputStream.m155800u(f178371x, extensionRegistryLite);
                                    this.f178385r = type3;
                                    if (builder != null) {
                                        builder.mo154316h(type3);
                                        this.f178385r = builder.m155120s();
                                    }
                                    this.f178373f |= 1024;
                                    continue;
                                case InterfaceC13347c3.d.b.f99519j /* 112 */:
                                    this.f178373f |= C13781a.f101803n;
                                    this.f178386s = codedInputStream.m155798s();
                                    continue;
                                default:
                                    if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                        break;
                                    }
                                    break;
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.m155958j(this);
                        }
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if (z3) {
                        this.f178374g = Collections.unmodifiableList(this.f178374g);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178372d = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if (z3) {
                this.f178374g = Collections.unmodifiableList(this.f178374g);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178372d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private Type(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178388u = (byte) -1;
            this.f178389v = -1;
            this.f178372d = extendableBuilder.m155922f();
        }

        private Type(boolean z2) {
            this.f178388u = (byte) -1;
            this.f178389v = -1;
            this.f178372d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: U */
        public static Type m155032U() {
            return f178370w;
        }

        /* JADX INFO: renamed from: u0 */
        private void m155033u0() {
            this.f178374g = Collections.emptyList();
            this.f178375h = false;
            this.f178376i = 0;
            this.f178377j = m155032U();
            this.f178378k = 0;
            this.f178379l = 0;
            this.f178380m = 0;
            this.f178381n = 0;
            this.f178382o = 0;
            this.f178383p = m155032U();
            this.f178384q = 0;
            this.f178385r = m155032U();
            this.f178386s = 0;
            this.f178387t = 0;
        }

        /* JADX INFO: renamed from: v0 */
        public static Builder m155034v0() {
            return Builder.m155104u();
        }

        /* JADX INFO: renamed from: w0 */
        public static Builder m155035w0(Type type) {
            return m155034v0().mo154316h(type);
        }

        /* JADX INFO: renamed from: O */
        public Type m155039O() {
            return this.f178385r;
        }

        /* JADX INFO: renamed from: P */
        public int m155040P() {
            return this.f178386s;
        }

        /* JADX INFO: renamed from: Q */
        public Argument m155041Q(int i3) {
            return (Argument) this.f178374g.get(i3);
        }

        /* JADX INFO: renamed from: R */
        public int m155042R() {
            return this.f178374g.size();
        }

        /* JADX INFO: renamed from: S */
        public List m155043S() {
            return this.f178374g;
        }

        /* JADX INFO: renamed from: T */
        public int m155044T() {
            return this.f178379l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public Type getDefaultInstanceForType() {
            return f178370w;
        }

        /* JADX INFO: renamed from: W */
        public int m155046W() {
            return this.f178387t;
        }

        /* JADX INFO: renamed from: X */
        public int m155047X() {
            return this.f178376i;
        }

        /* JADX INFO: renamed from: Y */
        public Type m155048Y() {
            return this.f178377j;
        }

        /* JADX INFO: renamed from: Z */
        public int m155049Z() {
            return this.f178378k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178373f & 4096) == 4096) {
                codedOutputStream.m155857a0(1, this.f178387t);
            }
            for (int i3 = 0; i3 < this.f178374g.size(); i3++) {
                codedOutputStream.m155860d0(2, (MessageLite) this.f178374g.get(i3));
            }
            if ((this.f178373f & 1) == 1) {
                codedOutputStream.m155842L(3, this.f178375h);
            }
            if ((this.f178373f & 2) == 2) {
                codedOutputStream.m155857a0(4, this.f178376i);
            }
            if ((this.f178373f & 4) == 4) {
                codedOutputStream.m155860d0(5, this.f178377j);
            }
            if ((this.f178373f & 16) == 16) {
                codedOutputStream.m155857a0(6, this.f178379l);
            }
            if ((this.f178373f & 32) == 32) {
                codedOutputStream.m155857a0(7, this.f178380m);
            }
            if ((this.f178373f & 8) == 8) {
                codedOutputStream.m155857a0(8, this.f178378k);
            }
            if ((this.f178373f & 64) == 64) {
                codedOutputStream.m155857a0(9, this.f178381n);
            }
            if ((this.f178373f & 256) == 256) {
                codedOutputStream.m155860d0(10, this.f178383p);
            }
            if ((this.f178373f & 512) == 512) {
                codedOutputStream.m155857a0(11, this.f178384q);
            }
            if ((this.f178373f & 128) == 128) {
                codedOutputStream.m155857a0(12, this.f178382o);
            }
            if ((this.f178373f & 1024) == 1024) {
                codedOutputStream.m155860d0(13, this.f178385r);
            }
            if ((this.f178373f & C13781a.f101803n) == 2048) {
                codedOutputStream.m155857a0(14, this.f178386s);
            }
            extensionWriterM155936v.m155937a(200, codedOutputStream);
            codedOutputStream.m155865i0(this.f178372d);
        }

        /* JADX INFO: renamed from: a0 */
        public boolean m155050a0() {
            return this.f178375h;
        }

        /* JADX INFO: renamed from: b0 */
        public Type m155051b0() {
            return this.f178383p;
        }

        /* JADX INFO: renamed from: c0 */
        public int m155052c0() {
            return this.f178384q;
        }

        /* JADX INFO: renamed from: d0 */
        public int m155053d0() {
            return this.f178382o;
        }

        /* JADX INFO: renamed from: e0 */
        public int m155054e0() {
            return this.f178380m;
        }

        /* JADX INFO: renamed from: f0 */
        public int m155055f0() {
            return this.f178381n;
        }

        /* JADX INFO: renamed from: g0 */
        public boolean m155056g0() {
            return (this.f178373f & 1024) == 1024;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178371x;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178389v;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178373f & 4096) == 4096 ? CodedOutputStream.m155829o(1, this.f178387t) : 0;
            for (int i4 = 0; i4 < this.f178374g.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(2, (MessageLite) this.f178374g.get(i4));
            }
            if ((this.f178373f & 1) == 1) {
                iM155829o += CodedOutputStream.m155815a(3, this.f178375h);
            }
            if ((this.f178373f & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(4, this.f178376i);
            }
            if ((this.f178373f & 4) == 4) {
                iM155829o += CodedOutputStream.m155833s(5, this.f178377j);
            }
            if ((this.f178373f & 16) == 16) {
                iM155829o += CodedOutputStream.m155829o(6, this.f178379l);
            }
            if ((this.f178373f & 32) == 32) {
                iM155829o += CodedOutputStream.m155829o(7, this.f178380m);
            }
            if ((this.f178373f & 8) == 8) {
                iM155829o += CodedOutputStream.m155829o(8, this.f178378k);
            }
            if ((this.f178373f & 64) == 64) {
                iM155829o += CodedOutputStream.m155829o(9, this.f178381n);
            }
            if ((this.f178373f & 256) == 256) {
                iM155829o += CodedOutputStream.m155833s(10, this.f178383p);
            }
            if ((this.f178373f & 512) == 512) {
                iM155829o += CodedOutputStream.m155829o(11, this.f178384q);
            }
            if ((this.f178373f & 128) == 128) {
                iM155829o += CodedOutputStream.m155829o(12, this.f178382o);
            }
            if ((this.f178373f & 1024) == 1024) {
                iM155829o += CodedOutputStream.m155833s(13, this.f178385r);
            }
            if ((this.f178373f & C13781a.f101803n) == 2048) {
                iM155829o += CodedOutputStream.m155829o(14, this.f178386s);
            }
            int iM155931q = iM155829o + m155931q() + this.f178372d.size();
            this.f178389v = iM155931q;
            return iM155931q;
        }

        /* JADX INFO: renamed from: i0 */
        public boolean m155057i0() {
            return (this.f178373f & C13781a.f101803n) == 2048;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178388u;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            for (int i3 = 0; i3 < m155042R(); i3++) {
                if (!m155041Q(i3).isInitialized()) {
                    this.f178388u = (byte) 0;
                    return false;
                }
            }
            if (m155061m0() && !m155048Y().isInitialized()) {
                this.f178388u = (byte) 0;
                return false;
            }
            if (m155064p0() && !m155051b0().isInitialized()) {
                this.f178388u = (byte) 0;
                return false;
            }
            if (m155056g0() && !m155039O().isInitialized()) {
                this.f178388u = (byte) 0;
                return false;
            }
            if (m155930p()) {
                this.f178388u = (byte) 1;
                return true;
            }
            this.f178388u = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: j0 */
        public boolean m155058j0() {
            return (this.f178373f & 16) == 16;
        }

        /* JADX INFO: renamed from: k0 */
        public boolean m155059k0() {
            return (this.f178373f & 4096) == 4096;
        }

        /* JADX INFO: renamed from: l0 */
        public boolean m155060l0() {
            return (this.f178373f & 2) == 2;
        }

        /* JADX INFO: renamed from: m0 */
        public boolean m155061m0() {
            return (this.f178373f & 4) == 4;
        }

        /* JADX INFO: renamed from: n0 */
        public boolean m155062n0() {
            return (this.f178373f & 8) == 8;
        }

        /* JADX INFO: renamed from: o0 */
        public boolean m155063o0() {
            return (this.f178373f & 1) == 1;
        }

        /* JADX INFO: renamed from: p0 */
        public boolean m155064p0() {
            return (this.f178373f & 256) == 256;
        }

        /* JADX INFO: renamed from: q0 */
        public boolean m155065q0() {
            return (this.f178373f & 512) == 512;
        }

        /* JADX INFO: renamed from: r0 */
        public boolean m155066r0() {
            return (this.f178373f & 128) == 128;
        }

        /* JADX INFO: renamed from: s0 */
        public boolean m155067s0() {
            return (this.f178373f & 32) == 32;
        }

        /* JADX INFO: renamed from: t0 */
        public boolean m155068t0() {
            return (this.f178373f & 64) == 64;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155034v0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155035w0(this);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<TypeAlias> implements TypeAliasOrBuilder {

        /* JADX INFO: renamed from: r */
        private static final TypeAlias f178425r;

        /* JADX INFO: renamed from: s */
        public static Parser f178426s = new AbstractParser<TypeAlias>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeAlias mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeAlias(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178427d;

        /* JADX INFO: renamed from: f */
        private int f178428f;

        /* JADX INFO: renamed from: g */
        private int f178429g;

        /* JADX INFO: renamed from: h */
        private int f178430h;

        /* JADX INFO: renamed from: i */
        private List f178431i;

        /* JADX INFO: renamed from: j */
        private Type f178432j;

        /* JADX INFO: renamed from: k */
        private int f178433k;

        /* JADX INFO: renamed from: l */
        private Type f178434l;

        /* JADX INFO: renamed from: m */
        private int f178435m;

        /* JADX INFO: renamed from: n */
        private List f178436n;

        /* JADX INFO: renamed from: o */
        private List f178437o;

        /* JADX INFO: renamed from: p */
        private byte f178438p;

        /* JADX INFO: renamed from: q */
        private int f178439q;

        /* JADX INFO: loaded from: classes4.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeAlias, Builder> implements TypeAliasOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178440f;

            /* JADX INFO: renamed from: h */
            private int f178442h;

            /* JADX INFO: renamed from: k */
            private int f178445k;

            /* JADX INFO: renamed from: m */
            private int f178447m;

            /* JADX INFO: renamed from: g */
            private int f178441g = 6;

            /* JADX INFO: renamed from: i */
            private List f178443i = Collections.emptyList();

            /* JADX INFO: renamed from: j */
            private Type f178444j = Type.m155032U();

            /* JADX INFO: renamed from: l */
            private Type f178446l = Type.m155032U();

            /* JADX INFO: renamed from: n */
            private List f178448n = Collections.emptyList();

            /* JADX INFO: renamed from: o */
            private List f178449o = Collections.emptyList();

            private Builder() {
                m155172y();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m155168u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m155169v() {
                if ((this.f178440f & 128) != 128) {
                    this.f178448n = new ArrayList(this.f178448n);
                    this.f178440f |= 128;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m155170w() {
                if ((this.f178440f & 4) != 4) {
                    this.f178443i = new ArrayList(this.f178443i);
                    this.f178440f |= 4;
                }
            }

            /* JADX INFO: renamed from: x */
            private void m155171x() {
                if ((this.f178440f & 256) != 256) {
                    this.f178449o = new ArrayList(this.f178449o);
                    this.f178440f |= 256;
                }
            }

            /* JADX INFO: renamed from: y */
            private void m155172y() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(TypeAlias typeAlias) {
                if (typeAlias == TypeAlias.m155136O()) {
                    return this;
                }
                if (typeAlias.m155160c0()) {
                    m155177E(typeAlias.m155150S());
                }
                if (typeAlias.m155161d0()) {
                    m155178F(typeAlias.m155151T());
                }
                if (!typeAlias.f178431i.isEmpty()) {
                    if (this.f178443i.isEmpty()) {
                        this.f178443i = typeAlias.f178431i;
                        this.f178440f &= -5;
                    } else {
                        m155170w();
                        this.f178443i.addAll(typeAlias.f178431i);
                    }
                }
                if (typeAlias.m155162e0()) {
                    m155175C(typeAlias.m155155X());
                }
                if (typeAlias.m155163f0()) {
                    m155179G(typeAlias.m155156Y());
                }
                if (typeAlias.m155158a0()) {
                    m155183z(typeAlias.m155148Q());
                }
                if (typeAlias.m155159b0()) {
                    m155176D(typeAlias.m155149R());
                }
                if (!typeAlias.f178436n.isEmpty()) {
                    if (this.f178448n.isEmpty()) {
                        this.f178448n = typeAlias.f178436n;
                        this.f178440f &= -129;
                    } else {
                        m155169v();
                        this.f178448n.addAll(typeAlias.f178436n);
                    }
                }
                if (!typeAlias.f178437o.isEmpty()) {
                    if (this.f178449o.isEmpty()) {
                        this.f178449o = typeAlias.f178437o;
                        this.f178440f &= -257;
                    } else {
                        m155171x();
                        this.f178449o.addAll(typeAlias.f178437o);
                    }
                }
                m155927p(typeAlias);
                m155923i(m155922f().m155741b(typeAlias.f178427d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                TypeAlias typeAlias = null;
                try {
                    try {
                        TypeAlias typeAlias2 = (TypeAlias) TypeAlias.f178426s.mo154293d(codedInputStream, extensionRegistryLite);
                        if (typeAlias2 != null) {
                            mo154316h(typeAlias2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        TypeAlias typeAlias3 = (TypeAlias) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            typeAlias = typeAlias3;
                            if (typeAlias != null) {
                                mo154316h(typeAlias);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (typeAlias != null) {
                        mo154316h(typeAlias);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: C */
            public Builder m155175C(Type type) {
                if ((this.f178440f & 8) != 8 || this.f178444j == Type.m155032U()) {
                    this.f178444j = type;
                } else {
                    this.f178444j = Type.m155035w0(this.f178444j).mo154316h(type).m155120s();
                }
                this.f178440f |= 8;
                return this;
            }

            /* JADX INFO: renamed from: D */
            public Builder m155176D(int i3) {
                this.f178440f |= 64;
                this.f178447m = i3;
                return this;
            }

            /* JADX INFO: renamed from: E */
            public Builder m155177E(int i3) {
                this.f178440f |= 1;
                this.f178441g = i3;
                return this;
            }

            /* JADX INFO: renamed from: F */
            public Builder m155178F(int i3) {
                this.f178440f |= 2;
                this.f178442h = i3;
                return this;
            }

            /* JADX INFO: renamed from: G */
            public Builder m155179G(int i3) {
                this.f178440f |= 16;
                this.f178445k = i3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public TypeAlias build() {
                TypeAlias typeAliasM155181s = m155181s();
                if (typeAliasM155181s.isInitialized()) {
                    return typeAliasM155181s;
                }
                throw AbstractMessageLite.Builder.m155717d(typeAliasM155181s);
            }

            /* JADX INFO: renamed from: s */
            public TypeAlias m155181s() {
                TypeAlias typeAlias = new TypeAlias(this);
                int i3 = this.f178440f;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                typeAlias.f178429g = this.f178441g;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                typeAlias.f178430h = this.f178442h;
                if ((this.f178440f & 4) == 4) {
                    this.f178443i = Collections.unmodifiableList(this.f178443i);
                    this.f178440f &= -5;
                }
                typeAlias.f178431i = this.f178443i;
                if ((i3 & 8) == 8) {
                    i4 |= 4;
                }
                typeAlias.f178432j = this.f178444j;
                if ((i3 & 16) == 16) {
                    i4 |= 8;
                }
                typeAlias.f178433k = this.f178445k;
                if ((i3 & 32) == 32) {
                    i4 |= 16;
                }
                typeAlias.f178434l = this.f178446l;
                if ((i3 & 64) == 64) {
                    i4 |= 32;
                }
                typeAlias.f178435m = this.f178447m;
                if ((this.f178440f & 128) == 128) {
                    this.f178448n = Collections.unmodifiableList(this.f178448n);
                    this.f178440f &= -129;
                }
                typeAlias.f178436n = this.f178448n;
                if ((this.f178440f & 256) == 256) {
                    this.f178449o = Collections.unmodifiableList(this.f178449o);
                    this.f178440f &= -257;
                }
                typeAlias.f178437o = this.f178449o;
                typeAlias.f178428f = i4;
                return typeAlias;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155168u().mo154316h(m155181s());
            }

            /* JADX INFO: renamed from: z */
            public Builder m155183z(Type type) {
                if ((this.f178440f & 32) != 32 || this.f178446l == Type.m155032U()) {
                    this.f178446l = type;
                } else {
                    this.f178446l = Type.m155035w0(this.f178446l).mo154316h(type).m155120s();
                }
                this.f178440f |= 32;
                return this;
            }
        }

        static {
            TypeAlias typeAlias = new TypeAlias(true);
            f178425r = typeAlias;
            typeAlias.m155137g0();
        }

        private TypeAlias(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Type.Builder builder;
            this.f178438p = (byte) -1;
            this.f178439q = -1;
            m155137g0();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        switch (iM155779K) {
                            case 0:
                                break;
                            case 8:
                                this.f178428f |= 1;
                                this.f178429g = codedInputStream.m155798s();
                                continue;
                            case 16:
                                this.f178428f |= 2;
                                this.f178430h = codedInputStream.m155798s();
                                continue;
                            case 26:
                                if ((i3 & 4) != 4) {
                                    this.f178431i = new ArrayList();
                                    i3 |= 4;
                                }
                                this.f178431i.add(codedInputStream.m155800u(TypeParameter.f178451q, extensionRegistryLite));
                                continue;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                builder = (this.f178428f & 4) == 4 ? this.f178432j.toBuilder() : null;
                                Type type = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178432j = type;
                                if (builder != null) {
                                    builder.mo154316h(type);
                                    this.f178432j = builder.m155120s();
                                }
                                this.f178428f |= 4;
                                continue;
                            case 40:
                                this.f178428f |= 8;
                                this.f178433k = codedInputStream.m155798s();
                                continue;
                            case 50:
                                builder = (this.f178428f & 16) == 16 ? this.f178434l.toBuilder() : null;
                                Type type2 = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                this.f178434l = type2;
                                if (builder != null) {
                                    builder.mo154316h(type2);
                                    this.f178434l = builder.m155120s();
                                }
                                this.f178428f |= 16;
                                continue;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                this.f178428f |= 32;
                                this.f178435m = codedInputStream.m155798s();
                                continue;
                            case 66:
                                if ((i3 & 128) != 128) {
                                    this.f178436n = new ArrayList();
                                    i3 |= 128;
                                }
                                this.f178436n.add(codedInputStream.m155800u(Annotation.f177996k, extensionRegistryLite));
                                continue;
                            case 248:
                                if ((i3 & 256) != 256) {
                                    this.f178437o = new ArrayList();
                                    i3 |= 256;
                                }
                                this.f178437o.add(Integer.valueOf(codedInputStream.m155798s()));
                                continue;
                            case IronSourceConstants.INTERSTITIAL_DAILY_CAPPED /* 250 */:
                                int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 256) != 256 && codedInputStream.m155786e() > 0) {
                                    this.f178437o = new ArrayList();
                                    i3 |= 256;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178437o.add(Integer.valueOf(codedInputStream.m155798s()));
                                }
                                codedInputStream.m155788i(iM155789j);
                                continue;
                            default:
                                if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                    break;
                                }
                                break;
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        if ((i3 & 4) == 4) {
                            this.f178431i = Collections.unmodifiableList(this.f178431i);
                        }
                        if ((i3 & 128) == 128) {
                            this.f178436n = Collections.unmodifiableList(this.f178436n);
                        }
                        if ((i3 & 256) == 256) {
                            this.f178437o = Collections.unmodifiableList(this.f178437o);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178427d = outputM155739p.m155758e();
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
            if ((i3 & 4) == 4) {
                this.f178431i = Collections.unmodifiableList(this.f178431i);
            }
            if ((i3 & 128) == 128) {
                this.f178436n = Collections.unmodifiableList(this.f178436n);
            }
            if ((i3 & 256) == 256) {
                this.f178437o = Collections.unmodifiableList(this.f178437o);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178427d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private TypeAlias(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178438p = (byte) -1;
            this.f178439q = -1;
            this.f178427d = extendableBuilder.m155922f();
        }

        private TypeAlias(boolean z2) {
            this.f178438p = (byte) -1;
            this.f178439q = -1;
            this.f178427d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: O */
        public static TypeAlias m155136O() {
            return f178425r;
        }

        /* JADX INFO: renamed from: g0 */
        private void m155137g0() {
            this.f178429g = 6;
            this.f178430h = 0;
            this.f178431i = Collections.emptyList();
            this.f178432j = Type.m155032U();
            this.f178433k = 0;
            this.f178434l = Type.m155032U();
            this.f178435m = 0;
            this.f178436n = Collections.emptyList();
            this.f178437o = Collections.emptyList();
        }

        /* JADX INFO: renamed from: i0 */
        public static Builder m155138i0() {
            return Builder.m155168u();
        }

        /* JADX INFO: renamed from: j0 */
        public static Builder m155139j0(TypeAlias typeAlias) {
            return m155138i0().mo154316h(typeAlias);
        }

        /* JADX INFO: renamed from: l0 */
        public static TypeAlias m155140l0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (TypeAlias) f178426s.mo155720a(inputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: L */
        public Annotation m155144L(int i3) {
            return (Annotation) this.f178436n.get(i3);
        }

        /* JADX INFO: renamed from: M */
        public int m155145M() {
            return this.f178436n.size();
        }

        /* JADX INFO: renamed from: N */
        public List m155146N() {
            return this.f178436n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public TypeAlias getDefaultInstanceForType() {
            return f178425r;
        }

        /* JADX INFO: renamed from: Q */
        public Type m155148Q() {
            return this.f178434l;
        }

        /* JADX INFO: renamed from: R */
        public int m155149R() {
            return this.f178435m;
        }

        /* JADX INFO: renamed from: S */
        public int m155150S() {
            return this.f178429g;
        }

        /* JADX INFO: renamed from: T */
        public int m155151T() {
            return this.f178430h;
        }

        /* JADX INFO: renamed from: U */
        public TypeParameter m155152U(int i3) {
            return (TypeParameter) this.f178431i.get(i3);
        }

        /* JADX INFO: renamed from: V */
        public int m155153V() {
            return this.f178431i.size();
        }

        /* JADX INFO: renamed from: W */
        public List m155154W() {
            return this.f178431i;
        }

        /* JADX INFO: renamed from: X */
        public Type m155155X() {
            return this.f178432j;
        }

        /* JADX INFO: renamed from: Y */
        public int m155156Y() {
            return this.f178433k;
        }

        /* JADX INFO: renamed from: Z */
        public List m155157Z() {
            return this.f178437o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178428f & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178429g);
            }
            if ((this.f178428f & 2) == 2) {
                codedOutputStream.m155857a0(2, this.f178430h);
            }
            for (int i3 = 0; i3 < this.f178431i.size(); i3++) {
                codedOutputStream.m155860d0(3, (MessageLite) this.f178431i.get(i3));
            }
            if ((this.f178428f & 4) == 4) {
                codedOutputStream.m155860d0(4, this.f178432j);
            }
            if ((this.f178428f & 8) == 8) {
                codedOutputStream.m155857a0(5, this.f178433k);
            }
            if ((this.f178428f & 16) == 16) {
                codedOutputStream.m155860d0(6, this.f178434l);
            }
            if ((this.f178428f & 32) == 32) {
                codedOutputStream.m155857a0(7, this.f178435m);
            }
            for (int i4 = 0; i4 < this.f178436n.size(); i4++) {
                codedOutputStream.m155860d0(8, (MessageLite) this.f178436n.get(i4));
            }
            for (int i5 = 0; i5 < this.f178437o.size(); i5++) {
                codedOutputStream.m155857a0(31, ((Integer) this.f178437o.get(i5)).intValue());
            }
            extensionWriterM155936v.m155937a(200, codedOutputStream);
            codedOutputStream.m155865i0(this.f178427d);
        }

        /* JADX INFO: renamed from: a0 */
        public boolean m155158a0() {
            return (this.f178428f & 16) == 16;
        }

        /* JADX INFO: renamed from: b0 */
        public boolean m155159b0() {
            return (this.f178428f & 32) == 32;
        }

        /* JADX INFO: renamed from: c0 */
        public boolean m155160c0() {
            return (this.f178428f & 1) == 1;
        }

        /* JADX INFO: renamed from: d0 */
        public boolean m155161d0() {
            return (this.f178428f & 2) == 2;
        }

        /* JADX INFO: renamed from: e0 */
        public boolean m155162e0() {
            return (this.f178428f & 4) == 4;
        }

        /* JADX INFO: renamed from: f0 */
        public boolean m155163f0() {
            return (this.f178428f & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178426s;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178439q;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178428f & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178429g) : 0;
            if ((this.f178428f & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178430h);
            }
            for (int i4 = 0; i4 < this.f178431i.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(3, (MessageLite) this.f178431i.get(i4));
            }
            if ((this.f178428f & 4) == 4) {
                iM155829o += CodedOutputStream.m155833s(4, this.f178432j);
            }
            if ((this.f178428f & 8) == 8) {
                iM155829o += CodedOutputStream.m155829o(5, this.f178433k);
            }
            if ((this.f178428f & 16) == 16) {
                iM155829o += CodedOutputStream.m155833s(6, this.f178434l);
            }
            if ((this.f178428f & 32) == 32) {
                iM155829o += CodedOutputStream.m155829o(7, this.f178435m);
            }
            for (int i5 = 0; i5 < this.f178436n.size(); i5++) {
                iM155829o += CodedOutputStream.m155833s(8, (MessageLite) this.f178436n.get(i5));
            }
            int iM155830p = 0;
            for (int i6 = 0; i6 < this.f178437o.size(); i6++) {
                iM155830p += CodedOutputStream.m155830p(((Integer) this.f178437o.get(i6)).intValue());
            }
            int size = iM155829o + iM155830p + (m155157Z().size() * 2) + m155931q() + this.f178427d.size();
            this.f178439q = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178438p;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (!m155161d0()) {
                this.f178438p = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m155153V(); i3++) {
                if (!m155152U(i3).isInitialized()) {
                    this.f178438p = (byte) 0;
                    return false;
                }
            }
            if (m155162e0() && !m155155X().isInitialized()) {
                this.f178438p = (byte) 0;
                return false;
            }
            if (m155158a0() && !m155148Q().isInitialized()) {
                this.f178438p = (byte) 0;
                return false;
            }
            for (int i4 = 0; i4 < m155145M(); i4++) {
                if (!m155144L(i4).isInitialized()) {
                    this.f178438p = (byte) 0;
                    return false;
                }
            }
            if (m155930p()) {
                this.f178438p = (byte) 1;
                return true;
            }
            this.f178438p = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155138i0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155139j0(this);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface TypeAliasOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface TypeOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<TypeParameter> implements TypeParameterOrBuilder {

        /* JADX INFO: renamed from: p */
        private static final TypeParameter f178450p;

        /* JADX INFO: renamed from: q */
        public static Parser f178451q = new AbstractParser<TypeParameter>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeParameter mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeParameter(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178452d;

        /* JADX INFO: renamed from: f */
        private int f178453f;

        /* JADX INFO: renamed from: g */
        private int f178454g;

        /* JADX INFO: renamed from: h */
        private int f178455h;

        /* JADX INFO: renamed from: i */
        private boolean f178456i;

        /* JADX INFO: renamed from: j */
        private Variance f178457j;

        /* JADX INFO: renamed from: k */
        private List f178458k;

        /* JADX INFO: renamed from: l */
        private List f178459l;

        /* JADX INFO: renamed from: m */
        private int f178460m;

        /* JADX INFO: renamed from: n */
        private byte f178461n;

        /* JADX INFO: renamed from: o */
        private int f178462o;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeParameter, Builder> implements TypeParameterOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178463f;

            /* JADX INFO: renamed from: g */
            private int f178464g;

            /* JADX INFO: renamed from: h */
            private int f178465h;

            /* JADX INFO: renamed from: i */
            private boolean f178466i;

            /* JADX INFO: renamed from: j */
            private Variance f178467j = Variance.INV;

            /* JADX INFO: renamed from: k */
            private List f178468k = Collections.emptyList();

            /* JADX INFO: renamed from: l */
            private List f178469l = Collections.emptyList();

            private Builder() {
                m155218x();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m155215u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m155216v() {
                if ((this.f178463f & 32) != 32) {
                    this.f178469l = new ArrayList(this.f178469l);
                    this.f178463f |= 32;
                }
            }

            /* JADX INFO: renamed from: w */
            private void m155217w() {
                if ((this.f178463f & 16) != 16) {
                    this.f178468k = new ArrayList(this.f178468k);
                    this.f178463f |= 16;
                }
            }

            /* JADX INFO: renamed from: x */
            private void m155218x() {
            }

            /* JADX INFO: renamed from: A */
            public Builder m155219A(int i3) {
                this.f178463f |= 1;
                this.f178464g = i3;
                return this;
            }

            /* JADX INFO: renamed from: B */
            public Builder m155220B(int i3) {
                this.f178463f |= 2;
                this.f178465h = i3;
                return this;
            }

            /* JADX INFO: renamed from: C */
            public Builder m155221C(boolean z2) {
                this.f178463f |= 4;
                this.f178466i = z2;
                return this;
            }

            /* JADX INFO: renamed from: D */
            public Builder m155222D(Variance variance) {
                variance.getClass();
                this.f178463f |= 8;
                this.f178467j = variance;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public TypeParameter build() {
                TypeParameter typeParameterM155224s = m155224s();
                if (typeParameterM155224s.isInitialized()) {
                    return typeParameterM155224s;
                }
                throw AbstractMessageLite.Builder.m155717d(typeParameterM155224s);
            }

            /* JADX INFO: renamed from: s */
            public TypeParameter m155224s() {
                TypeParameter typeParameter = new TypeParameter(this);
                int i3 = this.f178463f;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                typeParameter.f178454g = this.f178464g;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                typeParameter.f178455h = this.f178465h;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                typeParameter.f178456i = this.f178466i;
                if ((i3 & 8) == 8) {
                    i4 |= 8;
                }
                typeParameter.f178457j = this.f178467j;
                if ((this.f178463f & 16) == 16) {
                    this.f178468k = Collections.unmodifiableList(this.f178468k);
                    this.f178463f &= -17;
                }
                typeParameter.f178458k = this.f178468k;
                if ((this.f178463f & 32) == 32) {
                    this.f178469l = Collections.unmodifiableList(this.f178469l);
                    this.f178463f &= -33;
                }
                typeParameter.f178459l = this.f178469l;
                typeParameter.f178453f = i4;
                return typeParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155215u().mo154316h(m155224s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(TypeParameter typeParameter) {
                if (typeParameter == TypeParameter.m155191H()) {
                    return this;
                }
                if (typeParameter.m155207R()) {
                    m155219A(typeParameter.m155199J());
                }
                if (typeParameter.m155208S()) {
                    m155220B(typeParameter.m155200K());
                }
                if (typeParameter.m155209T()) {
                    m155221C(typeParameter.m155201L());
                }
                if (typeParameter.m155210U()) {
                    m155222D(typeParameter.m155206Q());
                }
                if (!typeParameter.f178458k.isEmpty()) {
                    if (this.f178468k.isEmpty()) {
                        this.f178468k = typeParameter.f178458k;
                        this.f178463f &= -17;
                    } else {
                        m155217w();
                        this.f178468k.addAll(typeParameter.f178458k);
                    }
                }
                if (!typeParameter.f178459l.isEmpty()) {
                    if (this.f178469l.isEmpty()) {
                        this.f178469l = typeParameter.f178459l;
                        this.f178463f &= -33;
                    } else {
                        m155216v();
                        this.f178469l.addAll(typeParameter.f178459l);
                    }
                }
                m155927p(typeParameter);
                m155923i(m155922f().m155741b(typeParameter.f178452d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                TypeParameter typeParameter = null;
                try {
                    try {
                        TypeParameter typeParameter2 = (TypeParameter) TypeParameter.f178451q.mo154293d(codedInputStream, extensionRegistryLite);
                        if (typeParameter2 != null) {
                            mo154316h(typeParameter2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        TypeParameter typeParameter3 = (TypeParameter) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            typeParameter = typeParameter3;
                            if (typeParameter != null) {
                                mo154316h(typeParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (typeParameter != null) {
                        mo154316h(typeParameter);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        public enum Variance implements Internal.EnumLite {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2);


            /* JADX INFO: renamed from: g */
            private static Internal.EnumLiteMap f178473g = new Internal.EnumLiteMap<Variance>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.Variance.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Variance findValueByNumber(int i3) {
                    return Variance.m155228a(i3);
                }
            };

            /* JADX INFO: renamed from: b */
            private final int f178475b;

            Variance(int i3, int i4) {
                this.f178475b = i4;
            }

            /* JADX INFO: renamed from: a */
            public static Variance m155228a(int i3) {
                if (i3 == 0) {
                    return IN;
                }
                if (i3 == 1) {
                    return OUT;
                }
                if (i3 != 2) {
                    return null;
                }
                return INV;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f178475b;
            }
        }

        static {
            TypeParameter typeParameter = new TypeParameter(true);
            f178450p = typeParameter;
            typeParameter.m155192V();
        }

        private TypeParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178460m = -1;
            this.f178461n = (byte) -1;
            this.f178462o = -1;
            m155192V();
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
                                this.f178453f |= 1;
                                this.f178454g = codedInputStream.m155798s();
                            } else if (iM155779K == 16) {
                                this.f178453f |= 2;
                                this.f178455h = codedInputStream.m155798s();
                            } else if (iM155779K == 24) {
                                this.f178453f |= 4;
                                this.f178456i = codedInputStream.m155790k();
                            } else if (iM155779K == 32) {
                                int iM155793n = codedInputStream.m155793n();
                                Variance varianceM155228a = Variance.m155228a(iM155793n);
                                if (varianceM155228a == null) {
                                    codedOutputStreamM155813J.m155871o0(iM155779K);
                                    codedOutputStreamM155813J.m155871o0(iM155793n);
                                } else {
                                    this.f178453f |= 8;
                                    this.f178457j = varianceM155228a;
                                }
                            } else if (iM155779K == 42) {
                                if ((i3 & 16) != 16) {
                                    this.f178458k = new ArrayList();
                                    i3 |= 16;
                                }
                                this.f178458k.add(codedInputStream.m155800u(Type.f178371x, extensionRegistryLite));
                            } else if (iM155779K == 48) {
                                if ((i3 & 32) != 32) {
                                    this.f178459l = new ArrayList();
                                    i3 |= 32;
                                }
                                this.f178459l.add(Integer.valueOf(codedInputStream.m155798s()));
                            } else if (iM155779K == 50) {
                                int iM155789j = codedInputStream.m155789j(codedInputStream.m155770A());
                                if ((i3 & 32) != 32 && codedInputStream.m155786e() > 0) {
                                    this.f178459l = new ArrayList();
                                    i3 |= 32;
                                }
                                while (codedInputStream.m155786e() > 0) {
                                    this.f178459l.add(Integer.valueOf(codedInputStream.m155798s()));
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
                    if ((i3 & 16) == 16) {
                        this.f178458k = Collections.unmodifiableList(this.f178458k);
                    }
                    if ((i3 & 32) == 32) {
                        this.f178459l = Collections.unmodifiableList(this.f178459l);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178452d = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if ((i3 & 16) == 16) {
                this.f178458k = Collections.unmodifiableList(this.f178458k);
            }
            if ((i3 & 32) == 32) {
                this.f178459l = Collections.unmodifiableList(this.f178459l);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178452d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private TypeParameter(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178460m = -1;
            this.f178461n = (byte) -1;
            this.f178462o = -1;
            this.f178452d = extendableBuilder.m155922f();
        }

        private TypeParameter(boolean z2) {
            this.f178460m = -1;
            this.f178461n = (byte) -1;
            this.f178462o = -1;
            this.f178452d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: H */
        public static TypeParameter m155191H() {
            return f178450p;
        }

        /* JADX INFO: renamed from: V */
        private void m155192V() {
            this.f178454g = 0;
            this.f178455h = 0;
            this.f178456i = false;
            this.f178457j = Variance.INV;
            this.f178458k = Collections.emptyList();
            this.f178459l = Collections.emptyList();
        }

        /* JADX INFO: renamed from: W */
        public static Builder m155193W() {
            return Builder.m155215u();
        }

        /* JADX INFO: renamed from: X */
        public static Builder m155194X(TypeParameter typeParameter) {
            return m155193W().mo154316h(typeParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public TypeParameter getDefaultInstanceForType() {
            return f178450p;
        }

        /* JADX INFO: renamed from: J */
        public int m155199J() {
            return this.f178454g;
        }

        /* JADX INFO: renamed from: K */
        public int m155200K() {
            return this.f178455h;
        }

        /* JADX INFO: renamed from: L */
        public boolean m155201L() {
            return this.f178456i;
        }

        /* JADX INFO: renamed from: M */
        public Type m155202M(int i3) {
            return (Type) this.f178458k.get(i3);
        }

        /* JADX INFO: renamed from: N */
        public int m155203N() {
            return this.f178458k.size();
        }

        /* JADX INFO: renamed from: O */
        public List m155204O() {
            return this.f178459l;
        }

        /* JADX INFO: renamed from: P */
        public List m155205P() {
            return this.f178458k;
        }

        /* JADX INFO: renamed from: Q */
        public Variance m155206Q() {
            return this.f178457j;
        }

        /* JADX INFO: renamed from: R */
        public boolean m155207R() {
            return (this.f178453f & 1) == 1;
        }

        /* JADX INFO: renamed from: S */
        public boolean m155208S() {
            return (this.f178453f & 2) == 2;
        }

        /* JADX INFO: renamed from: T */
        public boolean m155209T() {
            return (this.f178453f & 4) == 4;
        }

        /* JADX INFO: renamed from: U */
        public boolean m155210U() {
            return (this.f178453f & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155193W();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155194X(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178453f & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178454g);
            }
            if ((this.f178453f & 2) == 2) {
                codedOutputStream.m155857a0(2, this.f178455h);
            }
            if ((this.f178453f & 4) == 4) {
                codedOutputStream.m155842L(3, this.f178456i);
            }
            if ((this.f178453f & 8) == 8) {
                codedOutputStream.m155849S(4, this.f178457j.getNumber());
            }
            for (int i3 = 0; i3 < this.f178458k.size(); i3++) {
                codedOutputStream.m155860d0(5, (MessageLite) this.f178458k.get(i3));
            }
            if (m155204O().size() > 0) {
                codedOutputStream.m155871o0(50);
                codedOutputStream.m155871o0(this.f178460m);
            }
            for (int i4 = 0; i4 < this.f178459l.size(); i4++) {
                codedOutputStream.m155858b0(((Integer) this.f178459l.get(i4)).intValue());
            }
            extensionWriterM155936v.m155937a(1000, codedOutputStream);
            codedOutputStream.m155865i0(this.f178452d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178451q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178462o;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178453f & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178454g) : 0;
            if ((this.f178453f & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178455h);
            }
            if ((this.f178453f & 4) == 4) {
                iM155829o += CodedOutputStream.m155815a(3, this.f178456i);
            }
            if ((this.f178453f & 8) == 8) {
                iM155829o += CodedOutputStream.m155822h(4, this.f178457j.getNumber());
            }
            for (int i4 = 0; i4 < this.f178458k.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(5, (MessageLite) this.f178458k.get(i4));
            }
            int iM155830p = 0;
            for (int i5 = 0; i5 < this.f178459l.size(); i5++) {
                iM155830p += CodedOutputStream.m155830p(((Integer) this.f178459l.get(i5)).intValue());
            }
            int iM155830p2 = iM155829o + iM155830p;
            if (!m155204O().isEmpty()) {
                iM155830p2 = iM155830p2 + 1 + CodedOutputStream.m155830p(iM155830p);
            }
            this.f178460m = iM155830p;
            int iM155931q = iM155830p2 + m155931q() + this.f178452d.size();
            this.f178462o = iM155931q;
            return iM155931q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178461n;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (!m155207R()) {
                this.f178461n = (byte) 0;
                return false;
            }
            if (!m155208S()) {
                this.f178461n = (byte) 0;
                return false;
            }
            for (int i3 = 0; i3 < m155203N(); i3++) {
                if (!m155202M(i3).isInitialized()) {
                    this.f178461n = (byte) 0;
                    return false;
                }
            }
            if (m155930p()) {
                this.f178461n = (byte) 1;
                return true;
            }
            this.f178461n = (byte) 0;
            return false;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface TypeParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class TypeTable extends GeneratedMessageLite implements TypeTableOrBuilder {

        /* JADX INFO: renamed from: j */
        private static final TypeTable f178476j;

        /* JADX INFO: renamed from: k */
        public static Parser f178477k = new AbstractParser<TypeTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeTable mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeTable(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178478c;

        /* JADX INFO: renamed from: d */
        private int f178479d;

        /* JADX INFO: renamed from: f */
        private List f178480f;

        /* JADX INFO: renamed from: g */
        private int f178481g;

        /* JADX INFO: renamed from: h */
        private byte f178482h;

        /* JADX INFO: renamed from: i */
        private int f178483i;

        /* JADX INFO: loaded from: classes14.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TypeTable, Builder> implements TypeTableOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178484c;

            /* JADX INFO: renamed from: d */
            private List f178485d = Collections.emptyList();

            /* JADX INFO: renamed from: f */
            private int f178486f = -1;

            private Builder() {
                m155250r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155248p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155249q() {
                if ((this.f178484c & 1) != 1) {
                    this.f178485d = new ArrayList(this.f178485d);
                    this.f178484c |= 1;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m155250r() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeTable build() {
                TypeTable typeTableM155252n = m155252n();
                if (typeTableM155252n.isInitialized()) {
                    return typeTableM155252n;
                }
                throw AbstractMessageLite.Builder.m155717d(typeTableM155252n);
            }

            /* JADX INFO: renamed from: n */
            public TypeTable m155252n() {
                TypeTable typeTable = new TypeTable(this);
                int i3 = this.f178484c;
                if ((i3 & 1) == 1) {
                    this.f178485d = Collections.unmodifiableList(this.f178485d);
                    this.f178484c &= -2;
                }
                typeTable.f178480f = this.f178485d;
                int i4 = (i3 & 2) != 2 ? 0 : 1;
                typeTable.f178481g = this.f178486f;
                typeTable.f178479d = i4;
                return typeTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155248p().mo154316h(m155252n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(TypeTable typeTable) {
                if (typeTable == TypeTable.m155237t()) {
                    return this;
                }
                if (!typeTable.f178480f.isEmpty()) {
                    if (this.f178485d.isEmpty()) {
                        this.f178485d = typeTable.f178480f;
                        this.f178484c &= -2;
                    } else {
                        m155249q();
                        this.f178485d.addAll(typeTable.f178480f);
                    }
                }
                if (typeTable.m155245y()) {
                    m155256u(typeTable.m155241u());
                }
                m155923i(m155922f().m155741b(typeTable.f178478c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                TypeTable typeTable = null;
                try {
                    try {
                        TypeTable typeTable2 = (TypeTable) TypeTable.f178477k.mo154293d(codedInputStream, extensionRegistryLite);
                        if (typeTable2 != null) {
                            mo154316h(typeTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        TypeTable typeTable3 = (TypeTable) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            typeTable = typeTable3;
                            if (typeTable != null) {
                                mo154316h(typeTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (typeTable != null) {
                        mo154316h(typeTable);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: u */
            public Builder m155256u(int i3) {
                this.f178484c |= 2;
                this.f178486f = i3;
                return this;
            }
        }

        static {
            TypeTable typeTable = new TypeTable(true);
            f178476j = typeTable;
            typeTable.m155238z();
        }

        private TypeTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178482h = (byte) -1;
            this.f178483i = -1;
            m155238z();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 10) {
                                if (!z3) {
                                    this.f178480f = new ArrayList();
                                    z3 = true;
                                }
                                this.f178480f.add(codedInputStream.m155800u(Type.f178371x, extensionRegistryLite));
                            } else if (iM155779K == 16) {
                                this.f178479d |= 1;
                                this.f178481g = codedInputStream.m155798s();
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        if (z3) {
                            this.f178480f = Collections.unmodifiableList(this.f178480f);
                        }
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178478c = outputM155739p.m155758e();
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
            if (z3) {
                this.f178480f = Collections.unmodifiableList(this.f178480f);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178478c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private TypeTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178482h = (byte) -1;
            this.f178483i = -1;
            this.f178478c = builder.m155922f();
        }

        private TypeTable(boolean z2) {
            this.f178482h = (byte) -1;
            this.f178483i = -1;
            this.f178478c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: A */
        public static Builder m155230A() {
            return Builder.m155248p();
        }

        /* JADX INFO: renamed from: B */
        public static Builder m155231B(TypeTable typeTable) {
            return m155230A().mo154316h(typeTable);
        }

        /* JADX INFO: renamed from: t */
        public static TypeTable m155237t() {
            return f178476j;
        }

        /* JADX INFO: renamed from: z */
        private void m155238z() {
            this.f178480f = Collections.emptyList();
            this.f178481g = -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155230A();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155231B(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i3 = 0; i3 < this.f178480f.size(); i3++) {
                codedOutputStream.m155860d0(1, (MessageLite) this.f178480f.get(i3));
            }
            if ((this.f178479d & 1) == 1) {
                codedOutputStream.m155857a0(2, this.f178481g);
            }
            codedOutputStream.m155865i0(this.f178478c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178477k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178483i;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = 0;
            for (int i4 = 0; i4 < this.f178480f.size(); i4++) {
                iM155829o += CodedOutputStream.m155833s(1, (MessageLite) this.f178480f.get(i4));
            }
            if ((this.f178479d & 1) == 1) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178481g);
            }
            int size = iM155829o + this.f178478c.size();
            this.f178483i = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178482h;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            for (int i3 = 0; i3 < m155243w(); i3++) {
                if (!m155242v(i3).isInitialized()) {
                    this.f178482h = (byte) 0;
                    return false;
                }
            }
            this.f178482h = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: u */
        public int m155241u() {
            return this.f178481g;
        }

        /* JADX INFO: renamed from: v */
        public Type m155242v(int i3) {
            return (Type) this.f178480f.get(i3);
        }

        /* JADX INFO: renamed from: w */
        public int m155243w() {
            return this.f178480f.size();
        }

        /* JADX INFO: renamed from: x */
        public List m155244x() {
            return this.f178480f;
        }

        /* JADX INFO: renamed from: y */
        public boolean m155245y() {
            return (this.f178479d & 1) == 1;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface TypeTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ValueParameter> implements ValueParameterOrBuilder {

        /* JADX INFO: renamed from: o */
        private static final ValueParameter f178487o;

        /* JADX INFO: renamed from: p */
        public static Parser f178488p = new AbstractParser<ValueParameter>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public ValueParameter mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ValueParameter(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: d */
        private final ByteString f178489d;

        /* JADX INFO: renamed from: f */
        private int f178490f;

        /* JADX INFO: renamed from: g */
        private int f178491g;

        /* JADX INFO: renamed from: h */
        private int f178492h;

        /* JADX INFO: renamed from: i */
        private Type f178493i;

        /* JADX INFO: renamed from: j */
        private int f178494j;

        /* JADX INFO: renamed from: k */
        private Type f178495k;

        /* JADX INFO: renamed from: l */
        private int f178496l;

        /* JADX INFO: renamed from: m */
        private byte f178497m;

        /* JADX INFO: renamed from: n */
        private int f178498n;

        /* JADX INFO: loaded from: classes8.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<ValueParameter, Builder> implements ValueParameterOrBuilder {

            /* JADX INFO: renamed from: f */
            private int f178499f;

            /* JADX INFO: renamed from: g */
            private int f178500g;

            /* JADX INFO: renamed from: h */
            private int f178501h;

            /* JADX INFO: renamed from: j */
            private int f178503j;

            /* JADX INFO: renamed from: l */
            private int f178505l;

            /* JADX INFO: renamed from: i */
            private Type f178502i = Type.m155032U();

            /* JADX INFO: renamed from: k */
            private Type f178504k = Type.m155032U();

            private Builder() {
                m155287v();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: u */
            public static Builder m155286u() {
                return new Builder();
            }

            /* JADX INFO: renamed from: v */
            private void m155287v() {
            }

            /* JADX INFO: renamed from: A */
            public Builder m155288A(int i3) {
                this.f178499f |= 1;
                this.f178500g = i3;
                return this;
            }

            /* JADX INFO: renamed from: B */
            public Builder m155289B(int i3) {
                this.f178499f |= 2;
                this.f178501h = i3;
                return this;
            }

            /* JADX INFO: renamed from: C */
            public Builder m155290C(int i3) {
                this.f178499f |= 8;
                this.f178503j = i3;
                return this;
            }

            /* JADX INFO: renamed from: D */
            public Builder m155291D(int i3) {
                this.f178499f |= 32;
                this.f178505l = i3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public ValueParameter build() {
                ValueParameter valueParameterM155293s = m155293s();
                if (valueParameterM155293s.isInitialized()) {
                    return valueParameterM155293s;
                }
                throw AbstractMessageLite.Builder.m155717d(valueParameterM155293s);
            }

            /* JADX INFO: renamed from: s */
            public ValueParameter m155293s() {
                ValueParameter valueParameter = new ValueParameter(this);
                int i3 = this.f178499f;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                valueParameter.f178491g = this.f178500g;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                valueParameter.f178492h = this.f178501h;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                valueParameter.f178493i = this.f178502i;
                if ((i3 & 8) == 8) {
                    i4 |= 8;
                }
                valueParameter.f178494j = this.f178503j;
                if ((i3 & 16) == 16) {
                    i4 |= 16;
                }
                valueParameter.f178495k = this.f178504k;
                if ((i3 & 32) == 32) {
                    i4 |= 32;
                }
                valueParameter.f178496l = this.f178505l;
                valueParameter.f178490f = i4;
                return valueParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155286u().mo154316h(m155293s());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(ValueParameter valueParameter) {
                if (valueParameter == ValueParameter.m155262F()) {
                    return this;
                }
                if (valueParameter.m155276N()) {
                    m155288A(valueParameter.m155270H());
                }
                if (valueParameter.m155277O()) {
                    m155289B(valueParameter.m155271I());
                }
                if (valueParameter.m155278P()) {
                    m155297y(valueParameter.m155272J());
                }
                if (valueParameter.m155279Q()) {
                    m155290C(valueParameter.m155273K());
                }
                if (valueParameter.m155280R()) {
                    m155298z(valueParameter.m155274L());
                }
                if (valueParameter.m155281S()) {
                    m155291D(valueParameter.m155275M());
                }
                m155927p(valueParameter);
                m155923i(m155922f().m155741b(valueParameter.f178489d));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                ValueParameter valueParameter = null;
                try {
                    try {
                        ValueParameter valueParameter2 = (ValueParameter) ValueParameter.f178488p.mo154293d(codedInputStream, extensionRegistryLite);
                        if (valueParameter2 != null) {
                            mo154316h(valueParameter2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        ValueParameter valueParameter3 = (ValueParameter) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            valueParameter = valueParameter3;
                            if (valueParameter != null) {
                                mo154316h(valueParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (valueParameter != null) {
                        mo154316h(valueParameter);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: y */
            public Builder m155297y(Type type) {
                if ((this.f178499f & 4) != 4 || this.f178502i == Type.m155032U()) {
                    this.f178502i = type;
                } else {
                    this.f178502i = Type.m155035w0(this.f178502i).mo154316h(type).m155120s();
                }
                this.f178499f |= 4;
                return this;
            }

            /* JADX INFO: renamed from: z */
            public Builder m155298z(Type type) {
                if ((this.f178499f & 16) != 16 || this.f178504k == Type.m155032U()) {
                    this.f178504k = type;
                } else {
                    this.f178504k = Type.m155035w0(this.f178504k).mo154316h(type).m155120s();
                }
                this.f178499f |= 16;
                return this;
            }
        }

        static {
            ValueParameter valueParameter = new ValueParameter(true);
            f178487o = valueParameter;
            valueParameter.m155263T();
        }

        private ValueParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Type.Builder builder;
            this.f178497m = (byte) -1;
            this.f178498n = -1;
            m155263T();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 8) {
                                this.f178490f |= 1;
                                this.f178491g = codedInputStream.m155798s();
                            } else if (iM155779K != 16) {
                                if (iM155779K == 26) {
                                    builder = (this.f178490f & 4) == 4 ? this.f178493i.toBuilder() : null;
                                    Type type = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                    this.f178493i = type;
                                    if (builder != null) {
                                        builder.mo154316h(type);
                                        this.f178493i = builder.m155120s();
                                    }
                                    this.f178490f |= 4;
                                } else if (iM155779K == 34) {
                                    builder = (this.f178490f & 16) == 16 ? this.f178495k.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.m155800u(Type.f178371x, extensionRegistryLite);
                                    this.f178495k = type2;
                                    if (builder != null) {
                                        builder.mo154316h(type2);
                                        this.f178495k = builder.m155120s();
                                    }
                                    this.f178490f |= 16;
                                } else if (iM155779K == 40) {
                                    this.f178490f |= 8;
                                    this.f178494j = codedInputStream.m155798s();
                                } else if (iM155779K == 48) {
                                    this.f178490f |= 32;
                                    this.f178496l = codedInputStream.m155798s();
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            } else {
                                this.f178490f |= 2;
                                this.f178492h = codedInputStream.m155798s();
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178489d = outputM155739p.m155758e();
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
                this.f178489d = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private ValueParameter(GeneratedMessageLite.ExtendableBuilder extendableBuilder) {
            super(extendableBuilder);
            this.f178497m = (byte) -1;
            this.f178498n = -1;
            this.f178489d = extendableBuilder.m155922f();
        }

        private ValueParameter(boolean z2) {
            this.f178497m = (byte) -1;
            this.f178498n = -1;
            this.f178489d = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: F */
        public static ValueParameter m155262F() {
            return f178487o;
        }

        /* JADX INFO: renamed from: T */
        private void m155263T() {
            this.f178491g = 0;
            this.f178492h = 0;
            this.f178493i = Type.m155032U();
            this.f178494j = 0;
            this.f178495k = Type.m155032U();
            this.f178496l = 0;
        }

        /* JADX INFO: renamed from: U */
        public static Builder m155264U() {
            return Builder.m155286u();
        }

        /* JADX INFO: renamed from: V */
        public static Builder m155265V(ValueParameter valueParameter) {
            return m155264U().mo154316h(valueParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public ValueParameter getDefaultInstanceForType() {
            return f178487o;
        }

        /* JADX INFO: renamed from: H */
        public int m155270H() {
            return this.f178491g;
        }

        /* JADX INFO: renamed from: I */
        public int m155271I() {
            return this.f178492h;
        }

        /* JADX INFO: renamed from: J */
        public Type m155272J() {
            return this.f178493i;
        }

        /* JADX INFO: renamed from: K */
        public int m155273K() {
            return this.f178494j;
        }

        /* JADX INFO: renamed from: L */
        public Type m155274L() {
            return this.f178495k;
        }

        /* JADX INFO: renamed from: M */
        public int m155275M() {
            return this.f178496l;
        }

        /* JADX INFO: renamed from: N */
        public boolean m155276N() {
            return (this.f178490f & 1) == 1;
        }

        /* JADX INFO: renamed from: O */
        public boolean m155277O() {
            return (this.f178490f & 2) == 2;
        }

        /* JADX INFO: renamed from: P */
        public boolean m155278P() {
            return (this.f178490f & 4) == 4;
        }

        /* JADX INFO: renamed from: Q */
        public boolean m155279Q() {
            return (this.f178490f & 8) == 8;
        }

        /* JADX INFO: renamed from: R */
        public boolean m155280R() {
            return (this.f178490f & 16) == 16;
        }

        /* JADX INFO: renamed from: S */
        public boolean m155281S() {
            return (this.f178490f & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155264U();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155265V(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter extensionWriterM155936v = m155936v();
            if ((this.f178490f & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178491g);
            }
            if ((this.f178490f & 2) == 2) {
                codedOutputStream.m155857a0(2, this.f178492h);
            }
            if ((this.f178490f & 4) == 4) {
                codedOutputStream.m155860d0(3, this.f178493i);
            }
            if ((this.f178490f & 16) == 16) {
                codedOutputStream.m155860d0(4, this.f178495k);
            }
            if ((this.f178490f & 8) == 8) {
                codedOutputStream.m155857a0(5, this.f178494j);
            }
            if ((this.f178490f & 32) == 32) {
                codedOutputStream.m155857a0(6, this.f178496l);
            }
            extensionWriterM155936v.m155937a(200, codedOutputStream);
            codedOutputStream.m155865i0(this.f178489d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178488p;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178498n;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178490f & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178491g) : 0;
            if ((this.f178490f & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178492h);
            }
            if ((this.f178490f & 4) == 4) {
                iM155829o += CodedOutputStream.m155833s(3, this.f178493i);
            }
            if ((this.f178490f & 16) == 16) {
                iM155829o += CodedOutputStream.m155833s(4, this.f178495k);
            }
            if ((this.f178490f & 8) == 8) {
                iM155829o += CodedOutputStream.m155829o(5, this.f178494j);
            }
            if ((this.f178490f & 32) == 32) {
                iM155829o += CodedOutputStream.m155829o(6, this.f178496l);
            }
            int iM155931q = iM155829o + m155931q() + this.f178489d.size();
            this.f178498n = iM155931q;
            return iM155931q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178497m;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            if (!m155277O()) {
                this.f178497m = (byte) 0;
                return false;
            }
            if (m155278P() && !m155272J().isInitialized()) {
                this.f178497m = (byte) 0;
                return false;
            }
            if (m155280R() && !m155274L().isInitialized()) {
                this.f178497m = (byte) 0;
                return false;
            }
            if (m155930p()) {
                this.f178497m = (byte) 1;
                return true;
            }
            this.f178497m = (byte) 0;
            return false;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface ValueParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class VersionRequirement extends GeneratedMessageLite implements VersionRequirementOrBuilder {

        /* JADX INFO: renamed from: n */
        private static final VersionRequirement f178506n;

        /* JADX INFO: renamed from: o */
        public static Parser f178507o = new AbstractParser<VersionRequirement>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirement mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VersionRequirement(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178508c;

        /* JADX INFO: renamed from: d */
        private int f178509d;

        /* JADX INFO: renamed from: f */
        private int f178510f;

        /* JADX INFO: renamed from: g */
        private int f178511g;

        /* JADX INFO: renamed from: h */
        private Level f178512h;

        /* JADX INFO: renamed from: i */
        private int f178513i;

        /* JADX INFO: renamed from: j */
        private int f178514j;

        /* JADX INFO: renamed from: k */
        private VersionKind f178515k;

        /* JADX INFO: renamed from: l */
        private byte f178516l;

        /* JADX INFO: renamed from: m */
        private int f178517m;

        /* JADX INFO: loaded from: classes5.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirement, Builder> implements VersionRequirementOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178518c;

            /* JADX INFO: renamed from: d */
            private int f178519d;

            /* JADX INFO: renamed from: f */
            private int f178520f;

            /* JADX INFO: renamed from: h */
            private int f178522h;

            /* JADX INFO: renamed from: i */
            private int f178523i;

            /* JADX INFO: renamed from: g */
            private Level f178521g = Level.ERROR;

            /* JADX INFO: renamed from: j */
            private VersionKind f178524j = VersionKind.LANGUAGE_VERSION;

            private Builder() {
                m155328q();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155327p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155328q() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirement build() {
                VersionRequirement versionRequirementM155330n = m155330n();
                if (versionRequirementM155330n.isInitialized()) {
                    return versionRequirementM155330n;
                }
                throw AbstractMessageLite.Builder.m155717d(versionRequirementM155330n);
            }

            /* JADX INFO: renamed from: n */
            public VersionRequirement m155330n() {
                VersionRequirement versionRequirement = new VersionRequirement(this);
                int i3 = this.f178518c;
                int i4 = (i3 & 1) != 1 ? 0 : 1;
                versionRequirement.f178510f = this.f178519d;
                if ((i3 & 2) == 2) {
                    i4 |= 2;
                }
                versionRequirement.f178511g = this.f178520f;
                if ((i3 & 4) == 4) {
                    i4 |= 4;
                }
                versionRequirement.f178512h = this.f178521g;
                if ((i3 & 8) == 8) {
                    i4 |= 8;
                }
                versionRequirement.f178513i = this.f178522h;
                if ((i3 & 16) == 16) {
                    i4 |= 16;
                }
                versionRequirement.f178514j = this.f178523i;
                if ((i3 & 32) == 32) {
                    i4 |= 32;
                }
                versionRequirement.f178515k = this.f178524j;
                versionRequirement.f178509d = i4;
                return versionRequirement;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155327p().mo154316h(m155330n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(VersionRequirement versionRequirement) {
                if (versionRequirement == VersionRequirement.m155310w()) {
                    return this;
                }
                if (versionRequirement.m155317G()) {
                    m155337w(versionRequirement.m155311A());
                }
                if (versionRequirement.m155318H()) {
                    m155338x(versionRequirement.m155312B());
                }
                if (versionRequirement.m155315E()) {
                    m155335u(versionRequirement.m155323y());
                }
                if (versionRequirement.m155314D()) {
                    m155334t(versionRequirement.m155322x());
                }
                if (versionRequirement.m155316F()) {
                    m155336v(versionRequirement.m155324z());
                }
                if (versionRequirement.m155319I()) {
                    m155339y(versionRequirement.m155313C());
                }
                m155923i(m155922f().m155741b(versionRequirement.f178508c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                VersionRequirement versionRequirement = null;
                try {
                    try {
                        VersionRequirement versionRequirement2 = (VersionRequirement) VersionRequirement.f178507o.mo154293d(codedInputStream, extensionRegistryLite);
                        if (versionRequirement2 != null) {
                            mo154316h(versionRequirement2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        VersionRequirement versionRequirement3 = (VersionRequirement) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            versionRequirement = versionRequirement3;
                            if (versionRequirement != null) {
                                mo154316h(versionRequirement);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (versionRequirement != null) {
                        mo154316h(versionRequirement);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: t */
            public Builder m155334t(int i3) {
                this.f178518c |= 8;
                this.f178522h = i3;
                return this;
            }

            /* JADX INFO: renamed from: u */
            public Builder m155335u(Level level) {
                level.getClass();
                this.f178518c |= 4;
                this.f178521g = level;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public Builder m155336v(int i3) {
                this.f178518c |= 16;
                this.f178523i = i3;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public Builder m155337w(int i3) {
                this.f178518c |= 1;
                this.f178519d = i3;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public Builder m155338x(int i3) {
                this.f178518c |= 2;
                this.f178520f = i3;
                return this;
            }

            /* JADX INFO: renamed from: y */
            public Builder m155339y(VersionKind versionKind) {
                versionKind.getClass();
                this.f178518c |= 32;
                this.f178524j = versionKind;
                return this;
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        public enum Level implements Internal.EnumLite {
            WARNING(0, 0),
            ERROR(1, 1),
            HIDDEN(2, 2);


            /* JADX INFO: renamed from: g */
            private static Internal.EnumLiteMap f178528g = new Internal.EnumLiteMap<Level>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.Level.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Level findValueByNumber(int i3) {
                    return Level.m155340a(i3);
                }
            };

            /* JADX INFO: renamed from: b */
            private final int f178530b;

            Level(int i3, int i4) {
                this.f178530b = i4;
            }

            /* JADX INFO: renamed from: a */
            public static Level m155340a(int i3) {
                if (i3 == 0) {
                    return WARNING;
                }
                if (i3 == 1) {
                    return ERROR;
                }
                if (i3 != 2) {
                    return null;
                }
                return HIDDEN;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f178530b;
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum VersionKind implements Internal.EnumLite {
            LANGUAGE_VERSION(0, 0),
            COMPILER_VERSION(1, 1),
            API_VERSION(2, 2);


            /* JADX INFO: renamed from: g */
            private static Internal.EnumLiteMap f178534g = new Internal.EnumLiteMap<VersionKind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.VersionKind.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public VersionKind findValueByNumber(int i3) {
                    return VersionKind.m155342a(i3);
                }
            };

            /* JADX INFO: renamed from: b */
            private final int f178536b;

            VersionKind(int i3, int i4) {
                this.f178536b = i4;
            }

            /* JADX INFO: renamed from: a */
            public static VersionKind m155342a(int i3) {
                if (i3 == 0) {
                    return LANGUAGE_VERSION;
                }
                if (i3 == 1) {
                    return COMPILER_VERSION;
                }
                if (i3 != 2) {
                    return null;
                }
                return API_VERSION;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f178536b;
            }
        }

        static {
            VersionRequirement versionRequirement = new VersionRequirement(true);
            f178506n = versionRequirement;
            versionRequirement.m155299J();
        }

        private VersionRequirement(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178516l = (byte) -1;
            this.f178517m = -1;
            m155299J();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int iM155779K = codedInputStream.m155779K();
                        if (iM155779K != 0) {
                            if (iM155779K == 8) {
                                this.f178509d |= 1;
                                this.f178510f = codedInputStream.m155798s();
                            } else if (iM155779K == 16) {
                                this.f178509d |= 2;
                                this.f178511g = codedInputStream.m155798s();
                            } else if (iM155779K == 24) {
                                int iM155793n = codedInputStream.m155793n();
                                Level levelM155340a = Level.m155340a(iM155793n);
                                if (levelM155340a == null) {
                                    codedOutputStreamM155813J.m155871o0(iM155779K);
                                    codedOutputStreamM155813J.m155871o0(iM155793n);
                                } else {
                                    this.f178509d |= 4;
                                    this.f178512h = levelM155340a;
                                }
                            } else if (iM155779K == 32) {
                                this.f178509d |= 8;
                                this.f178513i = codedInputStream.m155798s();
                            } else if (iM155779K == 40) {
                                this.f178509d |= 16;
                                this.f178514j = codedInputStream.m155798s();
                            } else if (iM155779K == 48) {
                                int iM155793n2 = codedInputStream.m155793n();
                                VersionKind versionKindM155342a = VersionKind.m155342a(iM155793n2);
                                if (versionKindM155342a == null) {
                                    codedOutputStreamM155813J.m155871o0(iM155779K);
                                    codedOutputStreamM155813J.m155871o0(iM155793n2);
                                } else {
                                    this.f178509d |= 32;
                                    this.f178515k = versionKindM155342a;
                                }
                            } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                            }
                        }
                        z2 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStreamM155813J.m155841I();
                        } catch (IOException unused) {
                        } finally {
                            this.f178508c = outputM155739p.m155758e();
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
                this.f178508c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private VersionRequirement(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178516l = (byte) -1;
            this.f178517m = -1;
            this.f178508c = builder.m155922f();
        }

        private VersionRequirement(boolean z2) {
            this.f178516l = (byte) -1;
            this.f178517m = -1;
            this.f178508c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: J */
        private void m155299J() {
            this.f178510f = 0;
            this.f178511g = 0;
            this.f178512h = Level.ERROR;
            this.f178513i = 0;
            this.f178514j = 0;
            this.f178515k = VersionKind.LANGUAGE_VERSION;
        }

        /* JADX INFO: renamed from: K */
        public static Builder m155300K() {
            return Builder.m155327p();
        }

        /* JADX INFO: renamed from: L */
        public static Builder m155301L(VersionRequirement versionRequirement) {
            return m155300K().mo154316h(versionRequirement);
        }

        /* JADX INFO: renamed from: w */
        public static VersionRequirement m155310w() {
            return f178506n;
        }

        /* JADX INFO: renamed from: A */
        public int m155311A() {
            return this.f178510f;
        }

        /* JADX INFO: renamed from: B */
        public int m155312B() {
            return this.f178511g;
        }

        /* JADX INFO: renamed from: C */
        public VersionKind m155313C() {
            return this.f178515k;
        }

        /* JADX INFO: renamed from: D */
        public boolean m155314D() {
            return (this.f178509d & 8) == 8;
        }

        /* JADX INFO: renamed from: E */
        public boolean m155315E() {
            return (this.f178509d & 4) == 4;
        }

        /* JADX INFO: renamed from: F */
        public boolean m155316F() {
            return (this.f178509d & 16) == 16;
        }

        /* JADX INFO: renamed from: G */
        public boolean m155317G() {
            return (this.f178509d & 1) == 1;
        }

        /* JADX INFO: renamed from: H */
        public boolean m155318H() {
            return (this.f178509d & 2) == 2;
        }

        /* JADX INFO: renamed from: I */
        public boolean m155319I() {
            return (this.f178509d & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155300K();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155301L(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.f178509d & 1) == 1) {
                codedOutputStream.m155857a0(1, this.f178510f);
            }
            if ((this.f178509d & 2) == 2) {
                codedOutputStream.m155857a0(2, this.f178511g);
            }
            if ((this.f178509d & 4) == 4) {
                codedOutputStream.m155849S(3, this.f178512h.getNumber());
            }
            if ((this.f178509d & 8) == 8) {
                codedOutputStream.m155857a0(4, this.f178513i);
            }
            if ((this.f178509d & 16) == 16) {
                codedOutputStream.m155857a0(5, this.f178514j);
            }
            if ((this.f178509d & 32) == 32) {
                codedOutputStream.m155849S(6, this.f178515k.getNumber());
            }
            codedOutputStream.m155865i0(this.f178508c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178507o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178517m;
            if (i3 != -1) {
                return i3;
            }
            int iM155829o = (this.f178509d & 1) == 1 ? CodedOutputStream.m155829o(1, this.f178510f) : 0;
            if ((this.f178509d & 2) == 2) {
                iM155829o += CodedOutputStream.m155829o(2, this.f178511g);
            }
            if ((this.f178509d & 4) == 4) {
                iM155829o += CodedOutputStream.m155822h(3, this.f178512h.getNumber());
            }
            if ((this.f178509d & 8) == 8) {
                iM155829o += CodedOutputStream.m155829o(4, this.f178513i);
            }
            if ((this.f178509d & 16) == 16) {
                iM155829o += CodedOutputStream.m155829o(5, this.f178514j);
            }
            if ((this.f178509d & 32) == 32) {
                iM155829o += CodedOutputStream.m155822h(6, this.f178515k.getNumber());
            }
            int size = iM155829o + this.f178508c.size();
            this.f178517m = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178516l;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            this.f178516l = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: x */
        public int m155322x() {
            return this.f178513i;
        }

        /* JADX INFO: renamed from: y */
        public Level m155323y() {
            return this.f178512h;
        }

        /* JADX INFO: renamed from: z */
        public int m155324z() {
            return this.f178514j;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface VersionRequirementOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class VersionRequirementTable extends GeneratedMessageLite implements VersionRequirementTableOrBuilder {

        /* JADX INFO: renamed from: h */
        private static final VersionRequirementTable f178537h;

        /* JADX INFO: renamed from: i */
        public static Parser f178538i = new AbstractParser<VersionRequirementTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VersionRequirementTable(codedInputStream, extensionRegistryLite);
            }
        };

        /* JADX INFO: renamed from: c */
        private final ByteString f178539c;

        /* JADX INFO: renamed from: d */
        private List f178540d;

        /* JADX INFO: renamed from: f */
        private byte f178541f;

        /* JADX INFO: renamed from: g */
        private int f178542g;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements VersionRequirementTableOrBuilder {

            /* JADX INFO: renamed from: c */
            private int f178543c;

            /* JADX INFO: renamed from: d */
            private List f178544d = Collections.emptyList();

            private Builder() {
                m155359r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: p */
            public static Builder m155357p() {
                return new Builder();
            }

            /* JADX INFO: renamed from: q */
            private void m155358q() {
                if ((this.f178543c & 1) != 1) {
                    this.f178544d = new ArrayList(this.f178544d);
                    this.f178543c |= 1;
                }
            }

            /* JADX INFO: renamed from: r */
            private void m155359r() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable build() {
                VersionRequirementTable versionRequirementTableM155361n = m155361n();
                if (versionRequirementTableM155361n.isInitialized()) {
                    return versionRequirementTableM155361n;
                }
                throw AbstractMessageLite.Builder.m155717d(versionRequirementTableM155361n);
            }

            /* JADX INFO: renamed from: n */
            public VersionRequirementTable m155361n() {
                VersionRequirementTable versionRequirementTable = new VersionRequirementTable(this);
                if ((this.f178543c & 1) == 1) {
                    this.f178544d = Collections.unmodifiableList(this.f178544d);
                    this.f178543c &= -2;
                }
                versionRequirementTable.f178540d = this.f178544d;
                return versionRequirementTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public Builder mo154532n() {
                return m155357p().mo154316h(m155361n());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public Builder mo154316h(VersionRequirementTable versionRequirementTable) {
                if (versionRequirementTable == VersionRequirementTable.m155347r()) {
                    return this;
                }
                if (!versionRequirementTable.f178540d.isEmpty()) {
                    if (this.f178544d.isEmpty()) {
                        this.f178544d = versionRequirementTable.f178540d;
                        this.f178543c &= -2;
                    } else {
                        m155358q();
                        this.f178544d.addAll(versionRequirementTable.f178540d);
                    }
                }
                m155923i(m155922f().m155741b(versionRequirementTable.f178539c));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                VersionRequirementTable versionRequirementTable = null;
                try {
                    try {
                        VersionRequirementTable versionRequirementTable2 = (VersionRequirementTable) VersionRequirementTable.f178538i.mo154293d(codedInputStream, extensionRegistryLite);
                        if (versionRequirementTable2 != null) {
                            mo154316h(versionRequirementTable2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e3) {
                        VersionRequirementTable versionRequirementTable3 = (VersionRequirementTable) e3.m155957a();
                        try {
                            throw e3;
                        } catch (Throwable th) {
                            th = th;
                            versionRequirementTable = versionRequirementTable3;
                            if (versionRequirementTable != null) {
                                mo154316h(versionRequirementTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (versionRequirementTable != null) {
                        mo154316h(versionRequirementTable);
                    }
                    throw th;
                }
            }
        }

        static {
            VersionRequirementTable versionRequirementTable = new VersionRequirementTable(true);
            f178537h = versionRequirementTable;
            versionRequirementTable.m155348u();
        }

        private VersionRequirementTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.f178541f = (byte) -1;
            this.f178542g = -1;
            m155348u();
            ByteString.Output outputM155739p = ByteString.m155739p();
            CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputM155739p, 1);
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        try {
                            int iM155779K = codedInputStream.m155779K();
                            if (iM155779K != 0) {
                                if (iM155779K == 10) {
                                    if (!z3) {
                                        this.f178540d = new ArrayList();
                                        z3 = true;
                                    }
                                    this.f178540d.add(codedInputStream.m155800u(VersionRequirement.f178507o, extensionRegistryLite));
                                } else if (!mo155921m(codedInputStream, codedOutputStreamM155813J, extensionRegistryLite, iM155779K)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.m155958j(this);
                        }
                    } catch (IOException e4) {
                        throw new InvalidProtocolBufferException(e4.getMessage()).m155958j(this);
                    }
                } catch (Throwable th) {
                    if (z3) {
                        this.f178540d = Collections.unmodifiableList(this.f178540d);
                    }
                    try {
                        codedOutputStreamM155813J.m155841I();
                    } catch (IOException unused) {
                    } finally {
                        this.f178539c = outputM155739p.m155758e();
                    }
                    mo155920g();
                    throw th;
                }
            }
            if (z3) {
                this.f178540d = Collections.unmodifiableList(this.f178540d);
            }
            try {
                codedOutputStreamM155813J.m155841I();
            } catch (IOException unused2) {
            } finally {
                this.f178539c = outputM155739p.m155758e();
            }
            mo155920g();
        }

        private VersionRequirementTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f178541f = (byte) -1;
            this.f178542g = -1;
            this.f178539c = builder.m155922f();
        }

        private VersionRequirementTable(boolean z2) {
            this.f178541f = (byte) -1;
            this.f178542g = -1;
            this.f178539c = ByteString.f178886b;
        }

        /* JADX INFO: renamed from: r */
        public static VersionRequirementTable m155347r() {
            return f178537h;
        }

        /* JADX INFO: renamed from: u */
        private void m155348u() {
            this.f178540d = Collections.emptyList();
        }

        /* JADX INFO: renamed from: v */
        public static Builder m155349v() {
            return Builder.m155357p();
        }

        /* JADX INFO: renamed from: w */
        public static Builder m155350w(VersionRequirementTable versionRequirementTable) {
            return m155349v().mo154316h(versionRequirementTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: a */
        public void mo154287a(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i3 = 0; i3 < this.f178540d.size(); i3++) {
                codedOutputStream.m155860d0(1, (MessageLite) this.f178540d.get(i3));
            }
            codedOutputStream.m155865i0(this.f178539c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f178538i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i3 = this.f178542g;
            if (i3 != -1) {
                return i3;
            }
            int iM155833s = 0;
            for (int i4 = 0; i4 < this.f178540d.size(); i4++) {
                iM155833s += CodedOutputStream.m155833s(1, (MessageLite) this.f178540d.get(i4));
            }
            int size = iM155833s + this.f178539c.size();
            this.f178542g = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b3 = this.f178541f;
            if (b3 == 1) {
                return true;
            }
            if (b3 == 0) {
                return false;
            }
            this.f178541f = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: s */
        public int m155351s() {
            return this.f178540d.size();
        }

        /* JADX INFO: renamed from: t */
        public List m155352t() {
            return this.f178540d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m155349v();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m155350w(this);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface VersionRequirementTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum Visibility implements Internal.EnumLite {
        INTERNAL(0, 0),
        PRIVATE(1, 1),
        PROTECTED(2, 2),
        PUBLIC(3, 3),
        PRIVATE_TO_THIS(4, 4),
        LOCAL(5, 5);


        /* JADX INFO: renamed from: j */
        private static Internal.EnumLiteMap f178551j = new Internal.EnumLiteMap<Visibility>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Visibility.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Visibility findValueByNumber(int i3) {
                return Visibility.m155365a(i3);
            }
        };

        /* JADX INFO: renamed from: b */
        private final int f178553b;

        Visibility(int i3, int i4) {
            this.f178553b = i4;
        }

        /* JADX INFO: renamed from: a */
        public static Visibility m155365a(int i3) {
            if (i3 == 0) {
                return INTERNAL;
            }
            if (i3 == 1) {
                return PRIVATE;
            }
            if (i3 == 2) {
                return PROTECTED;
            }
            if (i3 == 3) {
                return PUBLIC;
            }
            if (i3 == 4) {
                return PRIVATE_TO_THIS;
            }
            if (i3 != 5) {
                return null;
            }
            return LOCAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f178553b;
        }
    }
}
