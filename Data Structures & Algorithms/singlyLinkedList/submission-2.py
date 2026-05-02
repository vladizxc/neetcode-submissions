class ListNode:
    def __init__(self, value: int, next = None):
        self.value = value
        self.next = next


class LinkedList:

    def __init__(self):
        self.head = None
        self.tail = None

    def iter(self, index: int):
        current = self.head
        i = 0

        while i < index and current is not None:
            current = current.next
            i += 1

        return current

    def get(self, index: int):
        current = self.iter(index)
        if current is None:
            return -1
        return current.value

    def insertHead(self, val: int):
        new_head = ListNode(val, self.head)
        self.head = new_head
        if self.tail is None:
            self.tail = self.head

    def insertTail(self, val: int):
        new_tail = ListNode(val, None)
        if self.tail is None:
            self.tail = new_tail
            self.head = new_tail
        else:
            self.tail.next = new_tail
            self.tail = new_tail

    def remove(self, index: int):
        if self.head is None:
            return False

        if index == 0:
            self.head = self.head.next
            if self.head is None:
                self.tail = None
            return True

        prev = self.iter(index - 1)

        if prev is None or prev.next is None:
            return False

        if prev.next is self.tail:
            self.tail = prev

        prev.next = prev.next.next
        return True

    def getTail(self):
        return self.tail

    def getValues(self):
        res = []
        current = self.head
        while current is not None:
            res.append(current.value)
            current = current.next
        return res
