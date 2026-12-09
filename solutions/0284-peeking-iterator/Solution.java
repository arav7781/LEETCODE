import java.util.Iterator;
import java.util.NoSuchElementException;

public class Solution {
    public static class PeekingIterator implements Iterator<Integer> {
        private final Iterator<Integer> iterator;
        private Integer cache;
        private boolean hasCache;
        
        public PeekingIterator(Iterator<Integer> iterator) {
            this.iterator = iterator;
            if (iterator.hasNext()) {
                cache = iterator.next();
                hasCache = true;
            } else {
                hasCache = false;
            }
        }
        
        public Integer peek() {
            if (!hasCache) {
                throw new NoSuchElementException();
            }
            return cache;
        }
        
        @Override
        public Integer next() {
            if (!hasCache) {
                throw new NoSuchElementException();
            }
            Integer result = cache;
            if (iterator.hasNext()) {
                cache = iterator.next();
                hasCache = true;
            } else {
                cache = null;
                hasCache = false;
            }
            return result;
        }
        
        @Override
        public boolean hasNext() {
            return hasCache;
        }
    }
}
