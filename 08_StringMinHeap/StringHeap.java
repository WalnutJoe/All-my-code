package L07;

/**
 * COSC 121 Summer 2025 Lab 7
 *
 * Fill out the missing min-heap methods to get a functioning
 * min-heap then get the heap-sort working.
 */
public class StringHeap {
    protected String[] heapData;
    protected int capacity;
    protected int count;

    public StringHeap() {this(1);}

    public StringHeap(int capacity) {
        heapData = new String[capacity];
        this.capacity = capacity;
        count = 0;
    }

    /** TODO
     * Calculates the left child index
     *
     * @param curIndex index of node looking for left child
     * @return index of the left child
     */
    public int getLeftIndex(int curIndex) {
    	return 2 * curIndex + 1;
    }

    /** TODO
     * Calculates the right child index
     *
     * @param curIndex index of node looking for right child
     * @return index of the right child
     */
    public int getRightIndex(int curIndex) {
    	return 2 * curIndex + 2;
    }

    /** TODO
     * Calculates the parent of the given node
     *
     * @param curIndex index of node looking for it's parent
     * @return index of the parent
     */
    public int getParentIndex(int curIndex) {
    	return (curIndex - 1) / 2;
    }

    /** TODO
     * Adds a new element to the heap.
     *
     * @param element
     */
    public void add(String element) { 
    	if (count >= capacity) { //数组太小则加翻倍
            doubleCapacity();
        }
        heapData[count] = element; //加入新的东西到组内，放在最后
        int index = count; //从最下方，也就是最开始的向上浮起来
        count++;

        // 向上堆叠！
        while (index > 0) {
            int parent = getParentIndex(index);
            if (heapData[index].compareTo(heapData[parent]) < 0) {
                // 如果该节点比父节点小，那么和父节点变换位置，一直浮上去，确保相对较小的在上面，防止只执行一次的removeRoot出错
                String temp = heapData[index];
                heapData[index] = heapData[parent];
                heapData[parent] = temp;
                index = parent;
            } else {
                break;
            }
        }
    }

    /** TODO
     * Removes the root from the heap, replacing it with next-lowest.
     *
     * @return element that was the root.
     */
    public String removeRoot() { //大问题！！：如果某个相对较小的数字在随机add时候卡在了中间，如何确保它能准确上浮？？？答：不可能，因为add那边已经排好了，不可能有较小的数字卡在中间
        if (count == 0) return null; //空的组（count是0）就回复null
        String oldRoot = heapData[0];  //记录下面将要移除的树图中最高的数字，也就是整个树图，或者说整个组最小的数字/字母，此情况一定是字母。
        // hint: make bottom-most element new root
        //      then do downward heapify
        
        heapData[0] = heapData[count - 1]; //把最后一个元素放在最顶端，同时覆盖掉将要移除的，也就是最小的
        count--; //假移除最后的元素，实际上还在组内，这个只是把我们要读取的组减小了。

        int index = 0; //从最上方，也就是刚刚换过去的元素向下沉下去
        while (true) { //如果子节点比自身小，则交换，一直循环直到最小的浮到最上面
            int left = getLeftIndex(index);
            int right = getRightIndex(index);
            int smallest = index; //设定最下层的数字

            if (left < count && heapData[left].compareTo(heapData[smallest]) < 0) { //对比当前元素的左子元素和右子元素，如果左更小，则换左
                smallest = left;
            }
            if (right < count && heapData[right].compareTo(heapData[smallest]) < 0) { //对比当前元素的右子元素和左子元素，如果右更小，则换右
                smallest = right;
            }
            if (smallest == index) { //若已经达到最下层，换无可换，则成功循环到最小的在最上面，停下
                break;
            }

            // 下面是，如果还有更小的，则交换后继续下沉。
            String temp = heapData[index];
            heapData[index] = heapData[smallest];
            heapData[smallest] = temp;
            index = smallest;
        }
        
        return oldRoot; //返回移除的最小的数字
    }

    /**
     * Gets current capacity of heap
     * @return current capacity of heap
     */
    public int getCapacity() { return heapData.length; }

    /** TODO
     * Internal method for doubling size of heapData array.
     */
    protected void doubleCapacity() { //数组数量翻倍！创建新的数组并复制过去，然后更新回来
    	int newCapacity = heapData.length * 2;
        String[] newHeap = new String[newCapacity];
        System.arraycopy(heapData, 0, newHeap, 0, heapData.length);
        heapData = newHeap;
        capacity = newCapacity;
    }

    /**
     * Utility method for dumping the heap
     * @return String with current state of heap
     */
    public String dumpHeap() { //test中调用了，这个文件里面完全没有用到这个
        if (count == 0)
            return "No items in heap."; //为空则返回这个
        StringBuilder sb = new StringBuilder("Heap: "); //初始化StringBuilder
        sb.append(heapData[0]); //添加堆顶元素
        for (int i = 1; i < count; ++i) { //继续添加剩下的元素，以“，”隔开
            sb.append(", ");
            sb.append(heapData[i]);
        }
        return sb.toString(); //返回StringBuilder的组合
    }

    /** TODO
     * Takes an array of strings and returns new sorted array
     * @param a array to be sorted
     * @return sorted array
     */
    public static String[] sort(String[] a) {
        String[] b = new String[a.length]; //创建一个组，容量为数组的长度

        // TODO heap sort using instance of the heap
        StringHeap heap = new StringHeap(a.length); //创建一个组，容量为数组的长度
        
        for (String s : a) { //所有字符加入组，自动组织成最小的堆
            heap.add(s);
        }
        
        for (int i = 0; i < a.length; i++) { //一个个的移除堆顶的最小元素，结果填入数组
            b[i] = heap.removeRoot();  // 要写入 b 而不是 result！
        }
        
        return b; //返回数组
    }

    public static void main(String[] args) { //手动示例
        // manual test
        String[] test = {"beam","alpha", "elf", "card", "dream", "fairy", "giant" };
        String[] sorted = StringHeap.sort(test);
        for (int i = 0; i < sorted.length; i++) {
            System.out.println(sorted[i]);
        }
    }
}
