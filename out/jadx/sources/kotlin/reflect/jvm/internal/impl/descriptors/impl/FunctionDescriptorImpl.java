package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {

    /* JADX INFO: renamed from: A */
    private Collection f176988A;

    /* JADX INFO: renamed from: B */
    private volatile Function0 f176989B;

    /* JADX INFO: renamed from: C */
    private final FunctionDescriptor f176990C;

    /* JADX INFO: renamed from: D */
    private final CallableMemberDescriptor.Kind f176991D;

    /* JADX INFO: renamed from: E */
    private FunctionDescriptor f176992E;

    /* JADX INFO: renamed from: F */
    protected Map f176993F;

    /* JADX INFO: renamed from: g */
    private List f176994g;

    /* JADX INFO: renamed from: h */
    private List f176995h;

    /* JADX INFO: renamed from: i */
    private KotlinType f176996i;

    /* JADX INFO: renamed from: j */
    private List f176997j;

    /* JADX INFO: renamed from: k */
    private ReceiverParameterDescriptor f176998k;

    /* JADX INFO: renamed from: l */
    private ReceiverParameterDescriptor f176999l;

    /* JADX INFO: renamed from: m */
    private Modality f177000m;

    /* JADX INFO: renamed from: n */
    private DescriptorVisibility f177001n;

    /* JADX INFO: renamed from: o */
    private boolean f177002o;

    /* JADX INFO: renamed from: p */
    private boolean f177003p;

    /* JADX INFO: renamed from: q */
    private boolean f177004q;

    /* JADX INFO: renamed from: r */
    private boolean f177005r;

    /* JADX INFO: renamed from: s */
    private boolean f177006s;

    /* JADX INFO: renamed from: t */
    private boolean f177007t;

    /* JADX INFO: renamed from: u */
    private boolean f177008u;

    /* JADX INFO: renamed from: v */
    private boolean f177009v;

    /* JADX INFO: renamed from: w */
    private boolean f177010w;

    /* JADX INFO: renamed from: x */
    private boolean f177011x;

    /* JADX INFO: renamed from: y */
    private boolean f177012y;

    /* JADX INFO: renamed from: z */
    private boolean f177013z;

    public class CopyConfiguration implements FunctionDescriptor.CopyBuilder<FunctionDescriptor> {

        /* JADX INFO: renamed from: a */
        protected TypeSubstitution f177017a;

        /* JADX INFO: renamed from: b */
        protected DeclarationDescriptor f177018b;

        /* JADX INFO: renamed from: c */
        protected Modality f177019c;

        /* JADX INFO: renamed from: d */
        protected DescriptorVisibility f177020d;

        /* JADX INFO: renamed from: e */
        protected FunctionDescriptor f177021e;

        /* JADX INFO: renamed from: f */
        protected CallableMemberDescriptor.Kind f177022f;

        /* JADX INFO: renamed from: g */
        protected List f177023g;

        /* JADX INFO: renamed from: h */
        protected List f177024h;

        /* JADX INFO: renamed from: i */
        protected ReceiverParameterDescriptor f177025i;

        /* JADX INFO: renamed from: j */
        protected ReceiverParameterDescriptor f177026j;

        /* JADX INFO: renamed from: k */
        protected KotlinType f177027k;

        /* JADX INFO: renamed from: l */
        protected Name f177028l;

        /* JADX INFO: renamed from: m */
        protected boolean f177029m;

        /* JADX INFO: renamed from: n */
        protected boolean f177030n;

        /* JADX INFO: renamed from: o */
        protected boolean f177031o;

        /* JADX INFO: renamed from: p */
        protected boolean f177032p;

        /* JADX INFO: renamed from: q */
        private boolean f177033q;

        /* JADX INFO: renamed from: r */
        private List f177034r;

        /* JADX INFO: renamed from: s */
        private Annotations f177035s;

        /* JADX INFO: renamed from: t */
        private boolean f177036t;

        /* JADX INFO: renamed from: u */
        private Map f177037u;

        /* JADX INFO: renamed from: v */
        private Boolean f177038v;

        /* JADX INFO: renamed from: w */
        protected boolean f177039w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ FunctionDescriptorImpl f177040x;

        public CopyConfiguration(FunctionDescriptorImpl functionDescriptorImpl, TypeSubstitution typeSubstitution, DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, List list, List list2, ReceiverParameterDescriptor receiverParameterDescriptor, KotlinType kotlinType, Name name) {
            if (typeSubstitution == null) {
                m152982u(0);
            }
            if (declarationDescriptor == null) {
                m152982u(1);
            }
            if (modality == null) {
                m152982u(2);
            }
            if (descriptorVisibility == null) {
                m152982u(3);
            }
            if (kind == null) {
                m152982u(4);
            }
            if (list == null) {
                m152982u(5);
            }
            if (list2 == null) {
                m152982u(6);
            }
            if (kotlinType == null) {
                m152982u(7);
            }
            this.f177040x = functionDescriptorImpl;
            this.f177021e = null;
            this.f177026j = functionDescriptorImpl.f176999l;
            this.f177029m = true;
            this.f177030n = false;
            this.f177031o = false;
            this.f177032p = false;
            this.f177033q = functionDescriptorImpl.mo152739D0();
            this.f177034r = null;
            this.f177035s = null;
            this.f177036t = functionDescriptorImpl.mo152740R();
            this.f177037u = new LinkedHashMap();
            this.f177038v = null;
            this.f177039w = false;
            this.f177017a = typeSubstitution;
            this.f177018b = declarationDescriptor;
            this.f177019c = modality;
            this.f177020d = descriptorVisibility;
            this.f177022f = kind;
            this.f177023g = list;
            this.f177024h = list2;
            this.f177025i = receiverParameterDescriptor;
            this.f177027k = kotlinType;
            this.f177028l = name;
        }

        /* JADX INFO: renamed from: u */
        private static /* synthetic */ void m152982u(int i3) {
            String str;
            int i4;
            switch (i3) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case 36:
                case C24020c9.f164484K /* 38 */:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case C24020c9.f164483J /* 35 */:
                case 37:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i3) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case 36:
                case C24020c9.f164484K /* 38 */:
                case 40:
                case 41:
                case 42:
                    i4 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case C24020c9.f164483J /* 35 */:
                case 37:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                default:
                    i4 = 3;
                    break;
            }
            Object[] objArr = new Object[i4];
            switch (i3) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case 36:
                case C24020c9.f164484K /* 38 */:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case C24020c9.f164483J /* 35 */:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i3) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case C24020c9.f164483J /* 35 */:
                case 37:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case C24020c9.f164484K /* 38 */:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i3) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case 36:
                case C24020c9.f164484K /* 38 */:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case C24020c9.f164483J /* 35 */:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i3) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case 36:
                case C24020c9.f164484K /* 38 */:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case C24020c9.f164483J /* 35 */:
                case 37:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152754l(Annotations annotations) {
            if (annotations == null) {
                m152982u(35);
            }
            this.f177035s = annotations;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152752j(boolean z2) {
            this.f177029m = z2;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152743a(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f177026j = receiverParameterDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152755m() {
            this.f177032p = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152744b(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f177025i = receiverParameterDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public CopyConfiguration m152993G(boolean z2) {
            this.f177038v = Boolean.valueOf(z2);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152757o() {
            this.f177036t = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152747e() {
            this.f177033q = true;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public CopyConfiguration m152996J(boolean z2) {
            this.f177039w = z2;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152761s(CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                m152982u(14);
            }
            this.f177022f = kind;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152759q(Modality modality) {
            if (modality == null) {
                m152982u(10);
            }
            this.f177019c = modality;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152748f(Name name) {
            if (name == null) {
                m152982u(17);
            }
            this.f177028l = name;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152751i(CallableMemberDescriptor callableMemberDescriptor) {
            this.f177021e = (FunctionDescriptor) callableMemberDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152760r(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m152982u(8);
            }
            this.f177018b = declarationDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152749g() {
            this.f177031o = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152750h(KotlinType kotlinType) {
            if (kotlinType == null) {
                m152982u(23);
            }
            this.f177027k = kotlinType;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152762t() {
            this.f177030n = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152745c(TypeSubstitution typeSubstitution) {
            if (typeSubstitution == null) {
                m152982u(37);
            }
            this.f177017a = typeSubstitution;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152753k(List list) {
            if (list == null) {
                m152982u(21);
            }
            this.f177034r = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152756n(List list) {
            if (list == null) {
                m152982u(19);
            }
            this.f177023g = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo152758p(DescriptorVisibility descriptorVisibility) {
            if (descriptorVisibility == null) {
                m152982u(12);
            }
            this.f177020d = descriptorVisibility;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        public FunctionDescriptor build() {
            return this.f177040x.mo152558I0(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: d */
        public FunctionDescriptor.CopyBuilder mo152746d(CallableDescriptor.UserDataKey userDataKey, Object obj) {
            if (userDataKey == null) {
                m152982u(39);
            }
            this.f177037u.put(userDataKey, obj);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected FunctionDescriptorImpl(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, Annotations annotations, Name name, CallableMemberDescriptor.Kind kind, SourceElement sourceElement) {
        super(declarationDescriptor, annotations, name, sourceElement);
        if (declarationDescriptor == null) {
            m152959S(0);
        }
        if (annotations == null) {
            m152959S(1);
        }
        if (name == null) {
            m152959S(2);
        }
        if (kind == null) {
            m152959S(3);
        }
        if (sourceElement == null) {
            m152959S(4);
        }
        this.f177001n = DescriptorVisibilities.f176750i;
        this.f177002o = false;
        this.f177003p = false;
        this.f177004q = false;
        this.f177005r = false;
        this.f177006s = false;
        this.f177007t = false;
        this.f177008u = false;
        this.f177009v = false;
        this.f177010w = false;
        this.f177011x = false;
        this.f177012y = true;
        this.f177013z = false;
        this.f176988A = null;
        this.f176989B = null;
        this.f176992E = null;
        this.f176993F = null;
        this.f176990C = functionDescriptor == null ? this : functionDescriptor;
        this.f176991D = kind;
    }

    /* JADX INFO: renamed from: J0 */
    private SourceElement m152955J0(boolean z2, FunctionDescriptor functionDescriptor) {
        SourceElement sourceElementMo152521f;
        if (z2) {
            if (functionDescriptor == null) {
                functionDescriptor = mo152665a();
            }
            sourceElementMo152521f = functionDescriptor.mo152521f();
        } else {
            sourceElementMo152521f = SourceElement.f176800a;
        }
        if (sourceElementMo152521f == null) {
            m152959S(27);
        }
        return sourceElementMo152521f;
    }

    /* JADX INFO: renamed from: K0 */
    public static List m152956K0(FunctionDescriptor functionDescriptor, List list, TypeSubstitutor typeSubstitutor) {
        if (list == null) {
            m152959S(28);
        }
        if (typeSubstitutor == null) {
            m152959S(29);
        }
        return m152957L0(functionDescriptor, list, typeSubstitutor, false, false, null);
    }

    /* JADX INFO: renamed from: L0 */
    public static List m152957L0(FunctionDescriptor functionDescriptor, List list, TypeSubstitutor typeSubstitutor, boolean z2, boolean z3, boolean[] zArr) {
        Function0<List<VariableDescriptor>> function0;
        if (list == null) {
            m152959S(30);
        }
        if (typeSubstitutor == null) {
            m152959S(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) it.next();
            KotlinType type = valueParameterDescriptor.getType();
            Variance variance = Variance.IN_VARIANCE;
            KotlinType kotlinTypeM157380p = typeSubstitutor.m157380p(type, variance);
            KotlinType kotlinTypeMo152837z0 = valueParameterDescriptor.mo152837z0();
            KotlinType kotlinTypeM157380p2 = kotlinTypeMo152837z0 == null ? null : typeSubstitutor.m157380p(kotlinTypeMo152837z0, variance);
            if (kotlinTypeM157380p == null) {
                return null;
            }
            if ((kotlinTypeM157380p != valueParameterDescriptor.getType() || kotlinTypeMo152837z0 != kotlinTypeM157380p2) && zArr != null) {
                zArr[0] = true;
            }
            if (valueParameterDescriptor instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration) {
                final List listM153148K0 = ((ValueParameterDescriptorImpl.WithDestructuringDeclaration) valueParameterDescriptor).m153148K0();
                function0 = new Function0<List<VariableDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl.2
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public List invoke() {
                        return listM153148K0;
                    }
                };
            } else {
                function0 = null;
            }
            arrayList.add(ValueParameterDescriptorImpl.m153144H0(functionDescriptor, z2 ? null : valueParameterDescriptor, valueParameterDescriptor.getIndex(), valueParameterDescriptor.getAnnotations(), valueParameterDescriptor.getName(), kotlinTypeM157380p, valueParameterDescriptor.mo152834P(), valueParameterDescriptor.mo152836w0(), valueParameterDescriptor.mo152835u0(), kotlinTypeM157380p2, z3 ? valueParameterDescriptor.mo152521f() : SourceElement.f176800a, function0));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P0 */
    private void m152958P0() {
        Function0 function0 = this.f176989B;
        if (function0 != null) {
            this.f176988A = (Collection) function0.invoke();
            this.f176989B = null;
        }
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m152959S(int i3) {
        String str;
        int i4;
        switch (i3) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i4 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i4 = 3;
                break;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i3) {
            case 9:
                objArr[1] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i3) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: W0 */
    private void m152960W0(boolean z2) {
        this.f177010w = z2;
    }

    /* JADX INFO: renamed from: X0 */
    private void m152961X0(boolean z2) {
        this.f177009v = z2;
    }

    /* JADX INFO: renamed from: Z0 */
    private void m152962Z0(FunctionDescriptor functionDescriptor) {
        this.f176992E = functionDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: A0 */
    public List mo152663A0() {
        List list = this.f176997j;
        if (list == null) {
            m152959S(13);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* JADX INFO: renamed from: D0 */
    public boolean mo152739D0() {
        return this.f177009v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: G0 */
    public FunctionDescriptor mo152672d0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z2) {
        FunctionDescriptor functionDescriptorBuild = mo152741l().mo152760r(declarationDescriptor).mo152759q(modality).mo152758p(descriptorVisibility).mo152761s(kind).mo152752j(z2).build();
        if (functionDescriptorBuild == null) {
            m152959S(26);
        }
        return functionDescriptorBuild;
    }

    /* JADX INFO: renamed from: H0 */
    protected abstract FunctionDescriptorImpl mo152557H0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement sourceElement);

    /* JADX INFO: renamed from: I0 */
    protected FunctionDescriptor mo152558I0(CopyConfiguration copyConfiguration) {
        ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl;
        ReceiverParameterDescriptor receiverParameterDescriptor;
        KotlinType kotlinTypeM157380p;
        if (copyConfiguration == null) {
            m152959S(25);
        }
        boolean[] zArr = new boolean[1];
        Annotations annotationsM152866a = copyConfiguration.f177035s != null ? AnnotationsKt.m152866a(getAnnotations(), copyConfiguration.f177035s) : getAnnotations();
        DeclarationDescriptor declarationDescriptor = copyConfiguration.f177018b;
        FunctionDescriptor functionDescriptor = copyConfiguration.f177021e;
        FunctionDescriptorImpl functionDescriptorImplMo152557H0 = mo152557H0(declarationDescriptor, functionDescriptor, copyConfiguration.f177022f, copyConfiguration.f177028l, annotationsM152866a, m152955J0(copyConfiguration.f177031o, functionDescriptor));
        List typeParameters = copyConfiguration.f177034r == null ? getTypeParameters() : copyConfiguration.f177034r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        final TypeSubstitutor typeSubstitutorM157184c = DescriptorSubstitutor.m157184c(typeParameters, copyConfiguration.f177017a, functionDescriptorImplMo152557H0, arrayList, zArr);
        if (typeSubstitutorM157184c == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!copyConfiguration.f177024h.isEmpty()) {
            int i3 = 0;
            for (ReceiverParameterDescriptor receiverParameterDescriptor2 : copyConfiguration.f177024h) {
                KotlinType kotlinTypeM157380p2 = typeSubstitutorM157184c.m157380p(receiverParameterDescriptor2.getType(), Variance.IN_VARIANCE);
                if (kotlinTypeM157380p2 == null) {
                    return null;
                }
                int i4 = i3 + 1;
                arrayList2.add(DescriptorFactory.m156323b(functionDescriptorImplMo152557H0, kotlinTypeM157380p2, ((ImplicitContextReceiver) receiverParameterDescriptor2.getValue()).mo156731a(), receiverParameterDescriptor2.getAnnotations(), i3));
                zArr[0] = zArr[0] | (kotlinTypeM157380p2 != receiverParameterDescriptor2.getType());
                i3 = i4;
            }
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = copyConfiguration.f177025i;
        if (receiverParameterDescriptor3 != null) {
            KotlinType kotlinTypeM157380p3 = typeSubstitutorM157184c.m157380p(receiverParameterDescriptor3.getType(), Variance.IN_VARIANCE);
            if (kotlinTypeM157380p3 == null) {
                return null;
            }
            ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl2 = new ReceiverParameterDescriptorImpl(functionDescriptorImplMo152557H0, new ExtensionReceiver(functionDescriptorImplMo152557H0, kotlinTypeM157380p3, copyConfiguration.f177025i.getValue()), copyConfiguration.f177025i.getAnnotations());
            zArr[0] = (kotlinTypeM157380p3 != copyConfiguration.f177025i.getType()) | zArr[0];
            receiverParameterDescriptorImpl = receiverParameterDescriptorImpl2;
        } else {
            receiverParameterDescriptorImpl = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor4 = copyConfiguration.f177026j;
        if (receiverParameterDescriptor4 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo152680c = receiverParameterDescriptor4.mo152680c(typeSubstitutorM157184c);
            if (receiverParameterDescriptorMo152680c == null) {
                return null;
            }
            zArr[0] = zArr[0] | (receiverParameterDescriptorMo152680c != copyConfiguration.f177026j);
            receiverParameterDescriptor = receiverParameterDescriptorMo152680c;
        } else {
            receiverParameterDescriptor = null;
        }
        List listM152957L0 = m152957L0(functionDescriptorImplMo152557H0, copyConfiguration.f177023g, typeSubstitutorM157184c, copyConfiguration.f177032p, copyConfiguration.f177031o, zArr);
        if (listM152957L0 == null || (kotlinTypeM157380p = typeSubstitutorM157184c.m157380p(copyConfiguration.f177027k, Variance.OUT_VARIANCE)) == null) {
            return null;
        }
        boolean z2 = zArr[0] | (kotlinTypeM157380p != copyConfiguration.f177027k);
        zArr[0] = z2;
        if (!z2 && copyConfiguration.f177039w) {
            return this;
        }
        functionDescriptorImplMo152557H0.mo152964N0(receiverParameterDescriptorImpl, receiverParameterDescriptor, arrayList2, arrayList, listM152957L0, kotlinTypeM157380p, copyConfiguration.f177019c, copyConfiguration.f177020d);
        functionDescriptorImplMo152557H0.m152974b1(this.f177002o);
        functionDescriptorImplMo152557H0.m152972Y0(this.f177003p);
        functionDescriptorImplMo152557H0.m152969T0(this.f177004q);
        functionDescriptorImplMo152557H0.m152973a1(this.f177005r);
        functionDescriptorImplMo152557H0.m152977e1(this.f177006s);
        functionDescriptorImplMo152557H0.m152976d1(this.f177011x);
        functionDescriptorImplMo152557H0.m152968S0(this.f177007t);
        functionDescriptorImplMo152557H0.m152967R0(this.f177008u);
        functionDescriptorImplMo152557H0.mo152970U0(this.f177012y);
        functionDescriptorImplMo152557H0.m152961X0(copyConfiguration.f177033q);
        functionDescriptorImplMo152557H0.m152960W0(copyConfiguration.f177036t);
        functionDescriptorImplMo152557H0.mo152971V0(copyConfiguration.f177038v != null ? copyConfiguration.f177038v.booleanValue() : this.f177013z);
        if (!copyConfiguration.f177037u.isEmpty() || this.f176993F != null) {
            Map map = copyConfiguration.f177037u;
            Map map2 = this.f176993F;
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                functionDescriptorImplMo152557H0.f176993F = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                functionDescriptorImplMo152557H0.f176993F = map;
            }
        }
        if (copyConfiguration.f177030n || mo152742x0() != null) {
            functionDescriptorImplMo152557H0.m152962Z0((mo152742x0() != null ? mo152742x0() : this).mo152680c(typeSubstitutorM157184c));
        }
        if (copyConfiguration.f177029m && !mo152665a().mo152667e().isEmpty()) {
            if (copyConfiguration.f177017a.mo153874f()) {
                Function0 function0 = this.f176989B;
                if (function0 != null) {
                    functionDescriptorImplMo152557H0.f176989B = function0;
                } else {
                    functionDescriptorImplMo152557H0.mo152671Q(mo152667e());
                }
            } else {
                functionDescriptorImplMo152557H0.f176989B = new Function0<Collection<FunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Collection invoke() {
                        SmartList smartList = new SmartList();
                        Iterator it = FunctionDescriptorImpl.this.mo152667e().iterator();
                        while (it.hasNext()) {
                            smartList.add(((FunctionDescriptor) it.next()).mo152680c(typeSubstitutorM157184c));
                        }
                        return smartList;
                    }
                };
            }
        }
        return functionDescriptorImplMo152557H0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: M */
    public Object mo152664M(CallableDescriptor.UserDataKey userDataKey) {
        Map map = this.f176993F;
        if (map == null) {
            return null;
        }
        return map.get(userDataKey);
    }

    /* JADX INFO: renamed from: M0 */
    public boolean mo152963M0() {
        return this.f177012y;
    }

    /* JADX INFO: renamed from: N0 */
    public FunctionDescriptorImpl mo152964N0(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List list, List list2, List list3, KotlinType kotlinType, Modality modality, DescriptorVisibility descriptorVisibility) {
        if (list == null) {
            m152959S(5);
        }
        if (list2 == null) {
            m152959S(6);
        }
        if (list3 == null) {
            m152959S(7);
        }
        if (descriptorVisibility == null) {
            m152959S(8);
        }
        this.f176994g = CollectionsKt.m151137o1(list2);
        this.f176995h = CollectionsKt.m151137o1(list3);
        this.f176996i = kotlinType;
        this.f177000m = modality;
        this.f177001n = descriptorVisibility;
        this.f176998k = receiverParameterDescriptor;
        this.f176999l = receiverParameterDescriptor2;
        this.f176997j = list;
        for (int i3 = 0; i3 < list2.size(); i3++) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) list2.get(i3);
            if (typeParameterDescriptor.getIndex() != i3) {
                throw new IllegalStateException(typeParameterDescriptor + " index is " + typeParameterDescriptor.getIndex() + " but position is " + i3);
            }
        }
        for (int i4 = 0; i4 < list3.size(); i4++) {
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) list3.get(i4);
            if (valueParameterDescriptor.getIndex() != i4) {
                throw new IllegalStateException(valueParameterDescriptor + "index is " + valueParameterDescriptor.getIndex() + " but position is " + i4);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: O0 */
    protected CopyConfiguration m152965O0(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m152959S(24);
        }
        return new CopyConfiguration(this, typeSubstitutor.m157376j(), mo152520b(), mo152525i(), getVisibility(), getKind(), mo152669h(), mo152663A0(), mo152668e0(), getReturnType(), null);
    }

    /* JADX INFO: renamed from: Q */
    public void mo152671Q(Collection collection) {
        if (collection == null) {
            m152959S(17);
        }
        this.f176988A = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).mo152740R()) {
                this.f177010w = true;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public void m152966Q0(CallableDescriptor.UserDataKey userDataKey, Object obj) {
        if (this.f176993F == null) {
            this.f176993F = new LinkedHashMap();
        }
        this.f176993F.put(userDataKey, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* JADX INFO: renamed from: R */
    public boolean mo152740R() {
        return this.f177010w;
    }

    /* JADX INFO: renamed from: R0 */
    public void m152967R0(boolean z2) {
        this.f177008u = z2;
    }

    /* JADX INFO: renamed from: S0 */
    public void m152968S0(boolean z2) {
        this.f177007t = z2;
    }

    /* JADX INFO: renamed from: T0 */
    public void m152969T0(boolean z2) {
        this.f177004q = z2;
    }

    /* JADX INFO: renamed from: U0 */
    public void mo152970U0(boolean z2) {
        this.f177012y = z2;
    }

    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.mo152015l(this, obj);
    }

    /* JADX INFO: renamed from: V0 */
    public void mo152971V0(boolean z2) {
        this.f177013z = z2;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m152972Y0(boolean z2) {
        this.f177003p = z2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public FunctionDescriptor mo152665a() {
        FunctionDescriptor functionDescriptor = this.f176990C;
        FunctionDescriptor functionDescriptorMo152665a = functionDescriptor == this ? this : functionDescriptor.mo152665a();
        if (functionDescriptorMo152665a == null) {
            m152959S(20);
        }
        return functionDescriptorMo152665a;
    }

    /* JADX INFO: renamed from: a1 */
    public void m152973a1(boolean z2) {
        this.f177005r = z2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo152666b0() {
        return this.f176999l;
    }

    /* JADX INFO: renamed from: b1 */
    public void m152974b1(boolean z2) {
        this.f177002o = z2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: c */
    public FunctionDescriptor mo152680c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m152959S(22);
        }
        return typeSubstitutor.m157377k() ? this : m152965O0(typeSubstitutor).mo152751i(mo152665a()).mo152749g().m152996J(true).build();
    }

    /* JADX INFO: renamed from: c1 */
    public void m152975c1(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152959S(11);
        }
        this.f176996i = kotlinType;
    }

    /* JADX INFO: renamed from: d1 */
    public void m152976d1(boolean z2) {
        this.f177011x = z2;
    }

    /* JADX INFO: renamed from: e */
    public Collection mo152667e() {
        m152958P0();
        Collection collectionEmptyList = this.f176988A;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m152959S(14);
        }
        return collectionEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo152668e0() {
        return this.f176998k;
    }

    /* JADX INFO: renamed from: e1 */
    public void m152977e1(boolean z2) {
        this.f177006s = z2;
    }

    /* JADX INFO: renamed from: f1 */
    public void m152978f1(DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m152959S(10);
        }
        this.f177001n = descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public CallableMemberDescriptor.Kind getKind() {
        CallableMemberDescriptor.Kind kind = this.f176991D;
        if (kind == null) {
            m152959S(21);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public KotlinType getReturnType() {
        return this.f176996i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public List getTypeParameters() {
        List list = this.f176994g;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility descriptorVisibility = this.f177001n;
        if (descriptorVisibility == null) {
            m152959S(16);
        }
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: h */
    public List mo152669h() {
        List list = this.f176995h;
        if (list == null) {
            m152959S(19);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: h0 */
    public boolean mo152524h0() {
        return this.f177008u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: i */
    public Modality mo152525i() {
        Modality modality = this.f177000m;
        if (modality == null) {
            m152959S(15);
        }
        return modality;
    }

    public boolean isExternal() {
        return this.f177004q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isInfix() {
        if (this.f177003p) {
            return true;
        }
        Iterator it = mo152665a().mo152667e().iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f177005r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isOperator() {
        if (this.f177002o) {
            return true;
        }
        Iterator it = mo152665a().mo152667e().iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isSuspend() {
        return this.f177011x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* JADX INFO: renamed from: l */
    public FunctionDescriptor.CopyBuilder mo152741l() {
        CopyConfiguration copyConfigurationM152965O0 = m152965O0(TypeSubstitutor.f179884b);
        if (copyConfigurationM152965O0 == null) {
            m152959S(23);
        }
        return copyConfigurationM152965O0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: n0 */
    public boolean mo152670n0() {
        return this.f177013z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo152531q0() {
        return this.f177007t;
    }

    /* JADX INFO: renamed from: x */
    public boolean mo152559x() {
        return this.f177006s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* JADX INFO: renamed from: x0 */
    public FunctionDescriptor mo152742x0() {
        return this.f176992E;
    }
}
