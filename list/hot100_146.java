package list;
import java.util.*;
/*LRU缓存机制
输入
2
5
put 1 1
put 2 2
get 1
put 3 3
get 2
输出
1 -1
*/

class LRUCache {

    // 双向链表节点
    class Node {
        int key;
        int value;

        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private int capacity;

    // key -> node
    private HashMap<Integer, Node> map;

    // 虚拟头尾节点
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {

        this.capacity = capacity;

        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // 获取
    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // 移到头部
        remove(node);
        addToHead(node);

        return node.value;
    }

    // 插入
    public void put(int key, int value) {

        // 已存在
        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.value = value;

            remove(node);
            addToHead(node);

        } else {

            // 新节点
            Node node = new Node(key, value);

            map.put(key, node);

            addToHead(node);

            // 超容量
            if (map.size() > capacity) {

                Node last = tail.prev;

                remove(last);

                map.remove(last.key);
            }
        }
    }

    // 删除节点
    private void remove(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // 插入头部
    private void addToHead(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }
}


public class hot100_146 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int capacity = sc.nextInt();

        int n = sc.nextInt();

        LRUCache cache = new LRUCache(capacity);

        for (int i = 0; i < n; i++) {

            String op = sc.next();

            if (op.equals("put")) {

                int key = sc.nextInt();
                int value = sc.nextInt();

                cache.put(key, value);

            } else {

                int key = sc.nextInt();

                System.out.println(cache.get(key));
            }
        }
    }
}
