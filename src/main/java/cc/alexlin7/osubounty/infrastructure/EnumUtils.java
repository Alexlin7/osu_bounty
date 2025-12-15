package cc.alexlin7.osubounty.infrastructure;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 列舉工具
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EnumUtils {

    /**
     * 建立依 int 反向查詢 Enumeration 的函數
     *
     * @param clazz  Class of enumeration
     * @param mapper Enumeration 與 T 的映射函數
     * @param <E>    Enumeration (查詢結果)
     * @return IntFunction&lt;E&gt;
     */
    public static <E extends Enum<E>> IntFunction<E> createLookupFunc(final Class<E> clazz,
                                                                      final ToIntFunction<E> mapper) {
        final E[] enumConstants = getEnumConstants(clazz);
        final int mapSize = calculateHashMapSizeByTotal(enumConstants.length);
        final Map<Integer, E> mutableMap =  HashMap.newHashMap(mapSize);
        for (final E enumType : enumConstants) {
            final int lookupInteger = mapper.applyAsInt(enumType);
            mutableMap.put(lookupInteger, enumType);
        }
        final Map<Integer, E> unmodifiableMap = Collections.unmodifiableMap(mutableMap);

        return unmodifiableMap::get;
    }

    /**
     * 建立依 T 反向查詢 Enumeration 的函數
     *
     * @param clazz  Class of enumeration
     * @param mapper Enumeration 與 T 的映射函數
     * @param <T>    反向查詢的 key
     * @param <E>    Enumeration (查詢結果)
     * @return Function&lt;T, E&gt;
     */
    public static <T, E extends Enum<E>> Function<T, E> createLookupFunc(final Class<E> clazz,
                                                                         final Function<E, T> mapper) {
        final E[] enumConstants = getEnumConstants(clazz);
        final int mapSize = calculateHashMapSizeByTotal(enumConstants.length);
        final Map<T, E> mutableMap = HashMap.newHashMap(mapSize);
        for (final E enumType : enumConstants) {
            final T lookupKey = mapper.apply(enumType);
            mutableMap.put(lookupKey, enumType);
        }
        final Map<T, E> unmodifiableMap = Collections.unmodifiableMap(mutableMap);

        return unmodifiableMap::get;
    }

    /**
     * 取得該 Enum 的所有 EnumType
     *
     * @param <E>   Enum
     * @param clazz Class of Enum
     * @return 該 Enum 的所有 EnumType
     */
    private static <E> E[] getEnumConstants(Class<E> clazz) {
        final E[] enumConstants = clazz.getEnumConstants();
        if (Objects.isNull(enumConstants)) {
            throw new IllegalStateException();
        }

        return enumConstants;
    }

    private static int calculateHashMapSizeByTotal(final int totalElements) {
        return (int) (totalElements / 0.75) + 1;
    }
}
