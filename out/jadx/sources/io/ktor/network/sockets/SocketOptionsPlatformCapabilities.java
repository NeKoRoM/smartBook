package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.channels.DatagramChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptionsPlatformCapabilities;", "", "<init>", "()V", "", "name", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/lang/Object;", "Ljava/nio/channels/SocketChannel;", "channel", "", "c", "(Ljava/nio/channels/SocketChannel;)V", "Ljava/nio/channels/ServerSocketChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/channels/ServerSocketChannel;)V", "Ljava/nio/channels/DatagramChannel;", "a", "(Ljava/nio/channels/DatagramChannel;)V", "", "Ljava/lang/reflect/Field;", "Ljava/util/Map;", "standardSocketOptions", "Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Method;", "channelSetOption", "serverChannelSetOption", "e", "datagramSetOption", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SocketOptionsPlatformCapabilities {

    /* JADX INFO: renamed from: a */
    public static final SocketOptionsPlatformCapabilities f168610a = new SocketOptionsPlatformCapabilities();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Map standardSocketOptions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Method channelSetOption;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Method serverChannelSetOption;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Method datagramSetOption;

    static {
        Map mapK;
        Method method;
        Method method2;
        Class<?> cls;
        Class<?> cls2;
        Method[] methods;
        int length;
        int i3;
        Class<?> cls3;
        Class<?> cls4;
        Method[] methods2;
        int length2;
        int i4;
        try {
            try {
                try {
                    Field[] fields = Class.forName("java.net.StandardSocketOptions").getFields();
                    if (fields != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Field field : fields) {
                            int modifiers = field.getModifiers();
                            if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && Modifier.isPublic(modifiers)) {
                                arrayList.add(field);
                            }
                        }
                        mapK = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList, 10)), 16));
                        for (Object obj : arrayList) {
                            String name = ((Field) obj).getName();
                            Intrinsics.m151743i(name, "it.name");
                            mapK.put(name, obj);
                        }
                    } else {
                        mapK = MapsKt.m151206k();
                    }
                    while (true) {
                        if (i4 >= length2) {
                            method = null;
                            break;
                        }
                        method = methods2[i4];
                        int modifiers2 = method.getModifiers();
                        if (Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2) && Intrinsics.m151739e(method.getName(), "setOption") && method.getParameterTypes().length == 2 && Intrinsics.m151739e(method.getReturnType(), cls4) && Intrinsics.m151739e(method.getParameterTypes()[0], cls3) && Intrinsics.m151739e(method.getParameterTypes()[1], Object.class)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    while (true) {
                        if (i3 >= length) {
                            method2 = null;
                            break;
                        }
                        method2 = methods[i3];
                        int modifiers3 = method2.getModifiers();
                        if (Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3) && Intrinsics.m151739e(method2.getName(), "setOption") && method2.getParameterTypes().length == 2 && Intrinsics.m151739e(method2.getReturnType(), cls2) && Intrinsics.m151739e(method2.getParameterTypes()[0], cls) && Intrinsics.m151739e(method2.getParameterTypes()[1], Object.class)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                } catch (Throwable unused) {
                    mapK = MapsKt.m151206k();
                }
                cls3 = Class.forName("java.net.SocketOption");
                cls4 = Class.forName("java.nio.channels.SocketChannel");
                methods2 = cls4.getMethods();
                Intrinsics.m151743i(methods2, "socketChannelClass.methods");
                length2 = methods2.length;
                i4 = 0;
            } catch (Throwable unused2) {
            }
            cls = Class.forName("java.net.SocketOption");
            cls2 = Class.forName("java.nio.channels.ServerSocketChannel");
            methods = cls2.getMethods();
            Intrinsics.m151743i(methods, "socketChannelClass.methods");
            length = methods.length;
            i3 = 0;
        } catch (Throwable unused3) {
        }
        standardSocketOptions = mapK;
        Method method3 = null;
        channelSetOption = method;
        serverChannelSetOption = method2;
        try {
            Class<?> cls5 = Class.forName("java.net.SocketOption");
            Class<?> cls6 = Class.forName("java.nio.channels.DatagramChannel");
            Method[] methods3 = cls6.getMethods();
            Intrinsics.m151743i(methods3, "socketChannelClass.methods");
            for (Method method4 : methods3) {
                int modifiers4 = method4.getModifiers();
                if (Modifier.isPublic(modifiers4) && !Modifier.isStatic(modifiers4) && Intrinsics.m151739e(method4.getName(), "setOption") && method4.getParameterTypes().length == 2 && Intrinsics.m151739e(method4.getReturnType(), cls6) && Intrinsics.m151739e(method4.getParameterTypes()[0], cls5) && Intrinsics.m151739e(method4.getParameterTypes()[1], Object.class)) {
                    method3 = method4;
                    break;
                }
            }
        } catch (Throwable unused4) {
        }
        datagramSetOption = method3;
    }

    private SocketOptionsPlatformCapabilities() {
    }

    /* JADX INFO: renamed from: d */
    private final Object m147706d(String name) throws IOException {
        Field field = (Field) standardSocketOptions.get(name);
        Object obj = field != null ? field.get(null) : null;
        if (obj != null) {
            return obj;
        }
        throw new IOException("Socket option " + name + " is not supported");
    }

    /* JADX INFO: renamed from: a */
    public final void m147707a(DatagramChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.m151744j(channel, "channel");
        Object objM147706d = m147706d("SO_REUSEPORT");
        Method method = datagramSetOption;
        Intrinsics.m151741g(method);
        method.invoke(channel, objM147706d, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: b */
    public final void m147708b(ServerSocketChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.m151744j(channel, "channel");
        Object objM147706d = m147706d("SO_REUSEPORT");
        Method method = serverChannelSetOption;
        Intrinsics.m151741g(method);
        method.invoke(channel, objM147706d, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: c */
    public final void m147709c(SocketChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.m151744j(channel, "channel");
        Object objM147706d = m147706d("SO_REUSEPORT");
        Method method = channelSetOption;
        Intrinsics.m151741g(method);
        method.invoke(channel, objM147706d, Boolean.TRUE);
    }
}
