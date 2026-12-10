package com.mbridge.msdk.newreward.function.command.retention;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes14.dex */
public class AutoNewProcess {
    public static void bind(Object obj) {
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (((AutoNew) field.getAnnotation(AutoNew.class)) != null) {
                field.setAccessible(true);
                try {
                    field.set(obj, field.getType().getConstructor(null).newInstance(null));
                } catch (IllegalAccessException e3) {
                    e3.printStackTrace();
                } catch (InstantiationException e4) {
                    e4.printStackTrace();
                } catch (NoSuchMethodException e5) {
                    e5.printStackTrace();
                } catch (InvocationTargetException e6) {
                    e6.printStackTrace();
                }
            }
        }
    }
}
