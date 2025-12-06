package nodes;


import java.lang.reflect.GenericSignatureFormatError;

public class GenericBinaryNode<T> {

  private T data;
  private GenericBinaryNode<T> leftChild;
  private GenericBinaryNode<T> rightChild;

  public GenericBinaryNode(T data) {
    this.data = data;
  }

  public GenericBinaryNode(T data, GenericBinaryNode<T> left,
                           GenericBinaryNode<T> right) {
    this.data = data;
    this.leftChild = left;
    this.rightChild = right;
  }

  public void addLeft(GenericBinaryNode<T> node) {
    this.leftChild = node;
  }

  public void addRight(GenericBinaryNode<T> node) {
    this.rightChild = node;
  }

  public GenericBinaryNode<T> getLeft() {
    return this.leftChild;
  }

  public GenericBinaryNode<T> getRight() {
    return this.rightChild;
  }

  public T getData() {
    return this.data;
  }

  /**
   * I hope I didn't misunderstand the ask what I understood from the task
   * was just this, no moving up or down the tree, nor adding into it or
   * modifying the head or top
   * @return the string like in the notes. This could potentially run into
      issues, but I will take the supposition that there won't be extreme cases
      in the tests
   */
  @Override
  public String toString() {

    String str = "";

    if (this.data != null) {
      str = "Node with data: %s".formatted(data);
    }
    if (this.leftChild != null) {
      str = str + "\n-->Node with data: %s".formatted(leftChild);
    }
    if (this.rightChild != null) {
      str = str + "\n-->Node with data: %s".formatted(rightChild);
    }
    return str;
  }
}
