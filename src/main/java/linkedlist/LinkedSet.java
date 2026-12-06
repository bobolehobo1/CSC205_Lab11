package linkedlist;

/**
 * A quick demo of how to implement a set using a singly-linked list
 * 
 * @author Beau Lang and Ly Pham
 *
 */
public class LinkedSet<T> {
  // ---------------------------------------------------------------
  // The body of the list is held in a singly-linked list
  private SLList<T> body;

  // ----------------------------------------------------------------
  // Constructor creates a new singly-linked list for the body
  public LinkedSet() {
    body = new SLList<T>();
  }

  // ----------------------------------------------------------------
  // member method simply delegates the membership testing to SLList
  public boolean member(T elm) {
    return body.member(elm);
  }

  // ----------------------------------------------------------------
  // Inserts a new element in to the set, if it not already there
  public void insert(T str) {
    // Write your code here:
    // if str is NOT a member of this set, insert str into this – i.e.
    // use the methods in SLList class above to check if str is already
    // in ‘body’ and if not use the appropriate method to insert it at
    // the end or at the front (order in a set does not matter)
    if (!member(str))
      body.insertAt(str, body.size());
    return;
  }

  // ----------------------------------------------------------------
  // Simple printing method, delegates the job to SLList
  public void printSet() {
    System.out.println(body.toString());
  }

  // ----------------------------------------------------------------
  // builds a set by inserting all elements of an array
  public void buildSet(T[] elements) {
    // Write your code here
    // Insert all elements one by one. CALL THE insert()METHOD YOU WROTE
    // ABOVE IN A LOOP TO DO THIS JOB
    if ( body.isEmpty() ) {
        for ( T str:elements ) { insert( str ); } 
    } 
  }

  // --------------------------------------------------------------
  // Returns the union of this set and the other set without
  // modifying this set or the other set
  public LinkedSet<T> union(LinkedSet<T> otherSet) {

    LinkedSet<T> result = new LinkedSet<T>();
    SLList<T> resultBody = result.body;
    SLList<T> otherBody = otherSet.body;

    // First insert all the elements into the set called result
    // Hint:
    // Use SLList methods on body and resultBody
    // to write this code
    body.resetCurrentElement();

    while (body.hasMoreElements()) {
      resultBody.insertAt(body.nextElement(), resultBody.size());
    }

    // Now insert all the elements of the other set that
    // are not in the set called result to write this code
    // Use SLList methods on resultBody and otherBody to do this
    otherBody.resetCurrentElement(); 

    while (otherBody.hasMoreElements()) { 
      result.insert(otherBody.nextElement()); 
    } 

    return result;
  }

  // --------------------------------------------------------------
  // Returns the intersection of this set and the other set
  // without modifying this set or the other set
  public LinkedSet<T> intersection(LinkedSet<T> otherSet) {
    LinkedSet<T> result = new LinkedSet<T>();
    SLList<T> resultBody = result.body;
    SLList<T> otherBody = otherSet.body;

    // For each element of this set, if it is also a
    // member of otherSet, then insert it into result
    // Hint:
    // Use SLList methods on body, otherBody and resultBody
    // to write this code. It is on similar lines to union()
    // in the sense that you will have to use methods from SLList
    // but the algorithm is slightly different
    body.resetCurrentElement();
    otherBody.resetCurrentElement();
    for ( int i=0; i<body.size(); i++ ) {
        if ( member(otherBody.nextElement()) ) {result.insert(otherBody.elementAt(i));}
        body.nextElement();
    }
    return result;
  }

}
