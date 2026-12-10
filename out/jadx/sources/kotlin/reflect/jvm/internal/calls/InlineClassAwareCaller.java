package kotlin.reflect.jvm.internal.calls;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001!B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001f¨\u0006\""}, m150671d2 = {"Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller;", "Ljava/lang/reflect/Member;", "M", "Lkotlin/reflect/jvm/internal/calls/Caller;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "caller", "", "isDefault", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "Lkotlin/reflect/jvm/internal/calls/Caller;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;", "c", "Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;", "data", "()Ljava/lang/reflect/Member;", "member", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "", "()Ljava/util/List;", "parameterTypes", "BoxUnboxData", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InlineClassAwareCaller<M extends Member> implements Caller<M> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Caller caller;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isDefault;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BoxUnboxData data;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;", "", "Lkotlin/ranges/IntRange;", "argumentRange", "", "Ljava/lang/reflect/Method;", "unbox", "box", "<init>", "(Lkotlin/ranges/IntRange;[Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "a", "()Lkotlin/ranges/IntRange;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()[Ljava/lang/reflect/Method;", "c", "()Ljava/lang/reflect/Method;", "Lkotlin/ranges/IntRange;", "getArgumentRange", "[Ljava/lang/reflect/Method;", "getUnbox", "Ljava/lang/reflect/Method;", "getBox", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class BoxUnboxData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final IntRange argumentRange;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Method[] unbox;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Method box;

        public BoxUnboxData(IntRange argumentRange, Method[] unbox, Method method) {
            Intrinsics.m151744j(argumentRange, "argumentRange");
            Intrinsics.m151744j(unbox, "unbox");
            this.argumentRange = argumentRange;
            this.unbox = unbox;
            this.box = method;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final IntRange getArgumentRange() {
            return this.argumentRange;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Method[] getUnbox() {
            return this.unbox;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Method getBox() {
            return this.box;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    public InlineClassAwareCaller(CallableMemberDescriptor descriptor, Caller caller, boolean z2) {
        BoxUnboxData boxUnboxData;
        Class clsM152338i;
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(caller, "caller");
        this.caller = caller;
        this.isDefault = z2;
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.m151741g(returnType);
        Class clsM152338i2 = InlineClassAwareCallerKt.m152338i(returnType);
        Method methodM152333d = clsM152338i2 != null ? InlineClassAwareCallerKt.m152333d(clsM152338i2, descriptor) : null;
        int i3 = 0;
        if (InlineClassesUtilsKt.m156379a(descriptor)) {
            boxUnboxData = new BoxUnboxData(IntRange.INSTANCE.m151886a(), new Method[0], methodM152333d);
        } else {
            int i4 = -1;
            if (!(caller instanceof CallerImpl.Method.BoundStatic)) {
                if (descriptor instanceof ConstructorDescriptor) {
                    if (!(caller instanceof BoundCaller)) {
                        i4 = 0;
                    }
                } else if (descriptor.mo152666b0() == null || (caller instanceof BoundCaller)) {
                    i4 = 0;
                } else {
                    DeclarationDescriptor declarationDescriptorMo152520b = descriptor.mo152520b();
                    Intrinsics.m151743i(declarationDescriptorMo152520b, "descriptor.containingDeclaration");
                    if (InlineClassesUtilsKt.m156380b(declarationDescriptorMo152520b)) {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = descriptor.mo152668e0();
            KotlinType type = receiverParameterDescriptorMo152668e0 != null ? receiverParameterDescriptorMo152668e0.getType() : null;
            if (type != null) {
                arrayList.add(type);
            } else if (descriptor instanceof ConstructorDescriptor) {
                ClassDescriptor classDescriptorMo152690I = ((ConstructorDescriptor) descriptor).mo152690I();
                Intrinsics.m151743i(classDescriptorMo152690I, "descriptor.constructedClass");
                if (classDescriptorMo152690I.mo152536w()) {
                    DeclarationDescriptor declarationDescriptorMo152520b2 = classDescriptorMo152690I.mo152520b();
                    Intrinsics.m151742h(declarationDescriptorMo152520b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList.add(((ClassDescriptor) declarationDescriptorMo152520b2).mo152678r());
                }
            } else {
                DeclarationDescriptor declarationDescriptorMo152520b3 = descriptor.mo152520b();
                Intrinsics.m151743i(declarationDescriptorMo152520b3, "descriptor.containingDeclaration");
                if ((declarationDescriptorMo152520b3 instanceof ClassDescriptor) && InlineClassesUtilsKt.m156380b(declarationDescriptorMo152520b3)) {
                    arrayList.add(((ClassDescriptor) declarationDescriptorMo152520b3).mo152678r());
                }
            }
            List listMo152669h = descriptor.mo152669h();
            Intrinsics.m151743i(listMo152669h, "descriptor.valueParameters");
            Iterator it = listMo152669h.iterator();
            while (it.hasNext()) {
                arrayList.add(((ValueParameterDescriptor) it.next()).getType());
            }
            int size = arrayList.size() + i4 + (this.isDefault ? ((arrayList.size() + 31) / 32) + 1 : 0) + (((descriptor instanceof FunctionDescriptor) && ((FunctionDescriptor) descriptor).isSuspend()) ? 1 : 0);
            if (CallerKt.m152326a(this) != size) {
                throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + CallerKt.m152326a(this) + " != " + size + "\nCalling: " + descriptor + "\nParameter types: " + getParameterTypes() + ")\nDefault: " + this.isDefault);
            }
            IntRange intRangeU = RangesKt.m151920u(Math.max(i4, 0), arrayList.size() + i4);
            Method[] methodArr = new Method[size];
            while (i3 < size) {
                methodArr[i3] = (i3 > intRangeU.getLast() || intRangeU.getFirst() > i3 || (clsM152338i = InlineClassAwareCallerKt.m152338i((KotlinType) arrayList.get(i3 - i4))) == null) ? null : InlineClassAwareCallerKt.m152335f(clsM152338i, descriptor);
                i3++;
            }
            boxUnboxData = new BoxUnboxData(intRangeU, methodArr, methodM152333d);
        }
        this.data = boxUnboxData;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* JADX INFO: renamed from: a */
    public Member getMember() {
        return this.caller.getMember();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* JADX INFO: renamed from: b */
    public List getParameterTypes() {
        return this.caller.getParameterTypes();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Intrinsics.m151744j(args, "args");
        BoxUnboxData boxUnboxData = this.data;
        IntRange argumentRange = boxUnboxData.getArgumentRange();
        Method[] unbox = boxUnboxData.getUnbox();
        Method box = boxUnboxData.getBox();
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(this, size)");
        int first = argumentRange.getFirst();
        int last = argumentRange.getLast();
        if (first <= last) {
            while (true) {
                Method method = unbox[first];
                Object objM152285g = args[first];
                if (method != null) {
                    if (objM152285g != null) {
                        objM152285g = method.invoke(objM152285g, null);
                    } else {
                        Class<?> returnType = method.getReturnType();
                        Intrinsics.m151743i(returnType, "method.returnType");
                        objM152285g = UtilKt.m152285g(returnType);
                    }
                }
                objArrCopyOf[first] = objM152285g;
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        Object objCall = this.caller.call(objArrCopyOf);
        return (box == null || (objInvoke = box.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
}
